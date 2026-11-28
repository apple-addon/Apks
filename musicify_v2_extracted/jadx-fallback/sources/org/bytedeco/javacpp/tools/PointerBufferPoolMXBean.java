package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class PointerBufferPoolMXBean implements java.lang.management.BufferPoolMXBean {
    private static final java.lang.String JAVACPP_MXBEAN_NAME = "javacpp";
    private static final org.bytedeco.javacpp.tools.Logger LOGGER = null;
    private static final javax.management.ObjectName OBJECT_NAME = null;

    static {
            java.lang.Class<org.bytedeco.javacpp.tools.PointerBufferPoolMXBean> r0 = org.bytedeco.javacpp.tools.PointerBufferPoolMXBean.class
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.tools.Logger.create(r0)
            org.bytedeco.javacpp.tools.PointerBufferPoolMXBean.LOGGER = r0
            javax.management.ObjectName r0 = new javax.management.ObjectName     // Catch: javax.management.MalformedObjectNameException -> L10
            java.lang.String r1 = "java.nio:type=BufferPool,name=javacpp"
            r0.<init>(r1)     // Catch: javax.management.MalformedObjectNameException -> L10
            goto L18
        L10:
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.tools.PointerBufferPoolMXBean.LOGGER
            java.lang.String r1 = "Could not create OBJECT_NAME for javacpp"
            r0.warn(r1)
            r0 = 0
        L18:
            org.bytedeco.javacpp.tools.PointerBufferPoolMXBean.OBJECT_NAME = r0
            return
    }

    public PointerBufferPoolMXBean() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void register() {
            javax.management.ObjectName r0 = org.bytedeco.javacpp.tools.PointerBufferPoolMXBean.OBJECT_NAME
            if (r0 == 0) goto L18
            javax.management.MBeanServer r1 = java.lang.management.ManagementFactory.getPlatformMBeanServer()     // Catch: java.lang.Throwable -> L11
            org.bytedeco.javacpp.tools.PointerBufferPoolMXBean r2 = new org.bytedeco.javacpp.tools.PointerBufferPoolMXBean     // Catch: java.lang.Throwable -> L11
            r2.<init>()     // Catch: java.lang.Throwable -> L11
            r1.registerMBean(r2, r0)     // Catch: java.lang.Throwable -> L11
            return
        L11:
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.tools.PointerBufferPoolMXBean.LOGGER
            java.lang.String r1 = "Could not register javacpp BufferPoolMXBean"
            r0.warn(r1)
        L18:
            return
    }

    public long getCount() {
            r2 = this;
            long r0 = org.bytedeco.javacpp.Pointer.totalCount()
            return r0
    }

    public long getMemoryUsed() {
            r2 = this;
            long r0 = org.bytedeco.javacpp.Pointer.totalBytes()
            return r0
    }

    public java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = "javacpp"
            return r0
    }

    public javax.management.ObjectName getObjectName() {
            r0 = this;
            javax.management.ObjectName r0 = org.bytedeco.javacpp.tools.PointerBufferPoolMXBean.OBJECT_NAME
            return r0
    }

    public long getTotalCapacity() {
            r2 = this;
            long r0 = org.bytedeco.javacpp.Pointer.maxPhysicalBytes()
            return r0
    }
}
