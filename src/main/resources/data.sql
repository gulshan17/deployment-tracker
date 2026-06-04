INSERT INTO deployment (id, service, status, duration, timestamp, commit_sha) VALUES
                                                                                  ('deploy_001', 'billing-api', 'SUCCESS', 120, TIMESTAMP '2025-04-28 10:00:00', 'abc123'),
                                                                                  ('deploy_002', 'billing-api', 'FAILED', 340, TIMESTAMP '2025-04-28 12:00:00', 'abc124'),
                                                                                  ('deploy_003', 'billing-api', 'SUCCESS', 150, TIMESTAMP '2025-04-29 09:15:00', 'abc125'),
                                                                                  ('deploy_004', 'billing-api', 'SUCCESS', 180, TIMESTAMP '2025-04-29 15:30:00', 'abc126'),
                                                                                  ('deploy_005', 'billing-api', 'FAILED', 420, TIMESTAMP '2025-04-30 08:45:00', 'abc127'),

                                                                                  ('deploy_006', 'user-service', 'SUCCESS', 95, TIMESTAMP '2025-04-28 11:00:00', 'def123'),
                                                                                  ('deploy_007', 'user-service', 'SUCCESS', 110, TIMESTAMP '2025-04-28 14:20:00', 'def124'),
                                                                                  ('deploy_008', 'user-service', 'FAILED', 260, TIMESTAMP '2025-04-29 10:00:00', 'def125'),
                                                                                  ('deploy_009', 'user-service', 'SUCCESS', 130, TIMESTAMP '2025-04-29 17:10:00', 'def126'),
                                                                                  ('deploy_010', 'user-service', 'SUCCESS', 105, TIMESTAMP '2025-04-30 09:50:00', 'def127'),

                                                                                  ('deploy_011', 'notification-service', 'SUCCESS', 80, TIMESTAMP '2025-04-28 09:30:00', 'ghi123'),
                                                                                  ('deploy_012', 'notification-service', 'FAILED', 240, TIMESTAMP '2025-04-28 16:45:00', 'ghi124'),
                                                                                  ('deploy_013', 'notification-service', 'SUCCESS', 90, TIMESTAMP '2025-04-29 11:20:00', 'ghi125'),
                                                                                  ('deploy_014', 'notification-service', 'SUCCESS', 100, TIMESTAMP '2025-04-29 18:00:00', 'ghi126'),
                                                                                  ('deploy_015', 'notification-service', 'FAILED', 310, TIMESTAMP '2025-04-30 13:10:00', 'ghi127'),

                                                                                  ('deploy_016', 'payment-api', 'SUCCESS', 170, TIMESTAMP '2025-04-28 10:40:00', 'jkl123'),
                                                                                  ('deploy_017', 'payment-api', 'FAILED', 500, TIMESTAMP '2025-04-28 19:00:00', 'jkl124'),
                                                                                  ('deploy_018', 'payment-api', 'SUCCESS', 160, TIMESTAMP '2025-04-29 09:00:00', 'jkl125'),
                                                                                  ('deploy_019', 'payment-api', 'SUCCESS', 190, TIMESTAMP '2025-04-29 20:30:00', 'jkl126'),
                                                                                  ('deploy_020', 'payment-api', 'FAILED', 450, TIMESTAMP '2025-04-30 15:00:00', 'jkl127'),

                                                                                  ('deploy_021', 'inventory-service', 'SUCCESS', 140, TIMESTAMP '2025-05-01 09:00:00', 'mno123'),
                                                                                  ('deploy_022', 'inventory-service', 'SUCCESS', 135, TIMESTAMP '2025-05-01 13:00:00', 'mno124'),
                                                                                  ('deploy_023', 'inventory-service', 'FAILED', 390, TIMESTAMP '2025-05-02 10:00:00', 'mno125'),
                                                                                  ('deploy_024', 'inventory-service', 'SUCCESS', 145, TIMESTAMP '2025-05-02 17:00:00', 'mno126'),
                                                                                  ('deploy_025', 'inventory-service', 'SUCCESS', 155, TIMESTAMP '2025-05-03 11:00:00', 'mno127'),

                                                                                  ('deploy_026', 'search-service', 'SUCCESS', 115, TIMESTAMP '2025-05-01 08:30:00', 'pqr123'),
                                                                                  ('deploy_027', 'search-service', 'FAILED', 280, TIMESTAMP '2025-05-01 18:15:00', 'pqr124'),
                                                                                  ('deploy_028', 'search-service', 'SUCCESS', 125, TIMESTAMP '2025-05-02 12:45:00', 'pqr125'),
                                                                                  ('deploy_029', 'search-service', 'SUCCESS', 118, TIMESTAMP '2025-05-03 09:20:00', 'pqr126'),
                                                                                  ('deploy_030', 'search-service', 'FAILED', 330, TIMESTAMP '2025-05-03 16:50:00', 'pqr127');