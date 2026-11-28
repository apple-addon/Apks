package com.google.android.gms.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public class AppMeasurement {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile com.google.android.gms.measurement.AppMeasurement f54204b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.measurement.AppMeasurement.a f54205a;

    /* JADX INFO: compiled from: MusicApp */
    public static class ConditionalUserProperty {

        @androidx.annotation.Keep
        public boolean mActive;

        @androidx.annotation.Keep
        public java.lang.String mAppId;

        @androidx.annotation.Keep
        public long mCreationTimestamp;

        @androidx.annotation.Keep
        public java.lang.String mExpiredEventName;

        @androidx.annotation.Keep
        public android.os.Bundle mExpiredEventParams;

        @androidx.annotation.Keep
        public java.lang.String mName;

        @androidx.annotation.Keep
        public java.lang.String mOrigin;

        @androidx.annotation.Keep
        public long mTimeToLive;

        @androidx.annotation.Keep
        public java.lang.String mTimedOutEventName;

        @androidx.annotation.Keep
        public android.os.Bundle mTimedOutEventParams;

        @androidx.annotation.Keep
        public java.lang.String mTriggerEventName;

        @androidx.annotation.Keep
        public long mTriggerTimeout;

        @androidx.annotation.Keep
        public java.lang.String mTriggeredEventName;

        @androidx.annotation.Keep
        public android.os.Bundle mTriggeredEventParams;

        @androidx.annotation.Keep
        public long mTriggeredTimestamp;

        @androidx.annotation.Keep
        public java.lang.Object mValue;

        public ConditionalUserProperty() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements Re.InterfaceC1978s2 {
    }

    public AppMeasurement(Re.R0 r2) {
            r1 = this;
            r1.<init>()
            com.google.android.gms.measurement.b r0 = new com.google.android.gms.measurement.b
            r0.<init>(r2)
            r1.f54205a = r0
            return
    }

    public AppMeasurement(Re.InterfaceC1978s2 r2) {
            r1 = this;
            r1.<init>()
            com.google.android.gms.measurement.a r0 = new com.google.android.gms.measurement.a
            r0.<init>(r2)
            r1.f54205a = r0
            return
    }

    @androidx.annotation.Keep
    @java.lang.Deprecated
    public static com.google.android.gms.measurement.AppMeasurement getInstance(android.content.Context r13) {
            com.google.android.gms.measurement.AppMeasurement r0 = com.google.android.gms.measurement.AppMeasurement.f54204b
            if (r0 != 0) goto L53
            java.lang.Class<com.google.android.gms.measurement.AppMeasurement> r1 = com.google.android.gms.measurement.AppMeasurement.class
            monitor-enter(r1)
            com.google.android.gms.measurement.AppMeasurement r0 = com.google.android.gms.measurement.AppMeasurement.f54204b     // Catch: java.lang.Throwable -> L32
            if (r0 != 0) goto L4f
            r0 = 0
            java.lang.Class<com.google.firebase.analytics.FirebaseAnalytics> r2 = com.google.firebase.analytics.FirebaseAnalytics.class
            java.lang.String r3 = "getScionFrontendApiImplementation"
            java.lang.Class<android.content.Context> r4 = android.content.Context.class
            java.lang.Class<android.os.Bundle> r5 = android.os.Bundle.class
            java.lang.Class[] r4 = new java.lang.Class[]{r4, r5}     // Catch: java.lang.Throwable -> L32
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r4)     // Catch: java.lang.Throwable -> L32
            java.lang.Object[] r3 = new java.lang.Object[]{r13, r0}     // Catch: java.lang.Throwable -> L32
            java.lang.Object r2 = r2.invoke(r0, r3)     // Catch: java.lang.Throwable -> L32
            Re.s2 r2 = (Re.InterfaceC1978s2) r2     // Catch: java.lang.Throwable -> L32
            goto L28
        L27:
            r2 = r0
        L28:
            if (r2 == 0) goto L35
            com.google.android.gms.measurement.AppMeasurement r13 = new com.google.android.gms.measurement.AppMeasurement     // Catch: java.lang.Throwable -> L32
            r13.<init>(r2)     // Catch: java.lang.Throwable -> L32
            com.google.android.gms.measurement.AppMeasurement.f54204b = r13     // Catch: java.lang.Throwable -> L32
            goto L4f
        L32:
            r0 = move-exception
            r13 = r0
            goto L51
        L35:
            com.google.android.gms.internal.measurement.x0 r2 = new com.google.android.gms.internal.measurement.x0     // Catch: java.lang.Throwable -> L32
            r7 = 1
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r3 = 0
            r5 = 0
            r2.<init>(r3, r5, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L32
            Re.R0 r13 = Re.R0.c(r13, r2, r0)     // Catch: java.lang.Throwable -> L32
            com.google.android.gms.measurement.AppMeasurement r0 = new com.google.android.gms.measurement.AppMeasurement     // Catch: java.lang.Throwable -> L32
            r0.<init>(r13)     // Catch: java.lang.Throwable -> L32
            com.google.android.gms.measurement.AppMeasurement.f54204b = r0     // Catch: java.lang.Throwable -> L32
        L4f:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L32
            goto L53
        L51:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L32
            throw r13
        L53:
            com.google.android.gms.measurement.AppMeasurement r13 = com.google.android.gms.measurement.AppMeasurement.f54204b
            return r13
    }

    @androidx.annotation.Keep
    public void beginAdUnitExposure(java.lang.String r1) {
            r0 = this;
            com.google.android.gms.measurement.AppMeasurement$a r0 = r0.f54205a
            r0.s(r1)
            return
    }

    @androidx.annotation.Keep
    public void clearConditionalUserProperty(java.lang.String r1, java.lang.String r2, android.os.Bundle r3) {
            r0 = this;
            com.google.android.gms.measurement.AppMeasurement$a r0 = r0.f54205a
            r0.p(r1, r2, r3)
            return
    }

    @androidx.annotation.Keep
    public void endAdUnitExposure(java.lang.String r1) {
            r0 = this;
            com.google.android.gms.measurement.AppMeasurement$a r0 = r0.f54205a
            r0.q(r1)
            return
    }

    @androidx.annotation.Keep
    public long generateEventId() {
            r2 = this;
            com.google.android.gms.measurement.AppMeasurement$a r2 = r2.f54205a
            long r0 = r2.e()
            return r0
    }

    @androidx.annotation.Keep
    public java.lang.String getAppInstanceId() {
            r0 = this;
            com.google.android.gms.measurement.AppMeasurement$a r0 = r0.f54205a
            java.lang.String r0 = r0.h()
            return r0
    }

    @androidx.annotation.Keep
    public java.util.List<com.google.android.gms.measurement.AppMeasurement.ConditionalUserProperty> getConditionalUserProperties(java.lang.String r10, java.lang.String r11) {
            r9 = this;
            com.google.android.gms.measurement.AppMeasurement$a r9 = r9.f54205a
            java.util.List r9 = r9.u(r10, r11)
            java.util.ArrayList r10 = new java.util.ArrayList
            if (r9 != 0) goto Lc
            r11 = 0
            goto L10
        Lc:
            int r11 = r9.size()
        L10:
            r10.<init>(r11)
            java.util.Iterator r9 = r9.iterator()
        L17:
            boolean r11 = r9.hasNext()
            if (r11 == 0) goto Lf5
            java.lang.Object r11 = r9.next()
            android.os.Bundle r11 = (android.os.Bundle) r11
            com.google.android.gms.measurement.AppMeasurement$ConditionalUserProperty r0 = new com.google.android.gms.measurement.AppMeasurement$ConditionalUserProperty
            r0.<init>()
            p283ne.C5538m.h(r11)
            java.lang.String r1 = "app_id"
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            r3 = 0
            java.lang.Object r1 = B3.h.s(r11, r1, r2, r3)
            java.lang.String r1 = (java.lang.String) r1
            r0.mAppId = r1
            java.lang.String r1 = "origin"
            java.lang.Object r1 = B3.h.s(r11, r1, r2, r3)
            java.lang.String r1 = (java.lang.String) r1
            r0.mOrigin = r1
            java.lang.String r1 = "name"
            java.lang.Object r1 = B3.h.s(r11, r1, r2, r3)
            java.lang.String r1 = (java.lang.String) r1
            r0.mName = r1
            java.lang.String r1 = "value"
            java.lang.Class<java.lang.Object> r4 = java.lang.Object.class
            java.lang.Object r1 = B3.h.s(r11, r1, r4, r3)
            r0.mValue = r1
            java.lang.String r1 = "trigger_event_name"
            java.lang.Object r1 = B3.h.s(r11, r1, r2, r3)
            java.lang.String r1 = (java.lang.String) r1
            r0.mTriggerEventName = r1
            r4 = 0
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            java.lang.String r4 = "trigger_timeout"
            java.lang.Class<java.lang.Long> r5 = java.lang.Long.class
            java.lang.Object r4 = B3.h.s(r11, r4, r5, r1)
            java.lang.Long r4 = (java.lang.Long) r4
            long r6 = r4.longValue()
            r0.mTriggerTimeout = r6
            java.lang.String r4 = "timed_out_event_name"
            java.lang.Object r4 = B3.h.s(r11, r4, r2, r3)
            java.lang.String r4 = (java.lang.String) r4
            r0.mTimedOutEventName = r4
            java.lang.String r4 = "timed_out_event_params"
            java.lang.Class<android.os.Bundle> r6 = android.os.Bundle.class
            java.lang.Object r4 = B3.h.s(r11, r4, r6, r3)
            android.os.Bundle r4 = (android.os.Bundle) r4
            r0.mTimedOutEventParams = r4
            java.lang.String r4 = "triggered_event_name"
            java.lang.Object r4 = B3.h.s(r11, r4, r2, r3)
            java.lang.String r4 = (java.lang.String) r4
            r0.mTriggeredEventName = r4
            java.lang.String r4 = "triggered_event_params"
            java.lang.Object r4 = B3.h.s(r11, r4, r6, r3)
            android.os.Bundle r4 = (android.os.Bundle) r4
            r0.mTriggeredEventParams = r4
            java.lang.String r4 = "time_to_live"
            java.lang.Object r4 = B3.h.s(r11, r4, r5, r1)
            java.lang.Long r4 = (java.lang.Long) r4
            long r7 = r4.longValue()
            r0.mTimeToLive = r7
            java.lang.String r4 = "expired_event_name"
            java.lang.Object r2 = B3.h.s(r11, r4, r2, r3)
            java.lang.String r2 = (java.lang.String) r2
            r0.mExpiredEventName = r2
            java.lang.String r2 = "expired_event_params"
            java.lang.Object r2 = B3.h.s(r11, r2, r6, r3)
            android.os.Bundle r2 = (android.os.Bundle) r2
            r0.mExpiredEventParams = r2
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            java.lang.String r3 = "active"
            java.lang.Class<java.lang.Boolean> r4 = java.lang.Boolean.class
            java.lang.Object r2 = B3.h.s(r11, r3, r4, r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r0.mActive = r2
            java.lang.String r2 = "creation_timestamp"
            java.lang.Object r2 = B3.h.s(r11, r2, r5, r1)
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            r0.mCreationTimestamp = r2
            java.lang.String r2 = "triggered_timestamp"
            java.lang.Object r11 = B3.h.s(r11, r2, r5, r1)
            java.lang.Long r11 = (java.lang.Long) r11
            long r1 = r11.longValue()
            r0.mTriggeredTimestamp = r1
            r10.add(r0)
            goto L17
        Lf5:
            return r10
    }

    @androidx.annotation.Keep
    public java.lang.String getCurrentScreenClass() {
            r0 = this;
            com.google.android.gms.measurement.AppMeasurement$a r0 = r0.f54205a
            java.lang.String r0 = r0.g()
            return r0
    }

    @androidx.annotation.Keep
    public java.lang.String getCurrentScreenName() {
            r0 = this;
            com.google.android.gms.measurement.AppMeasurement$a r0 = r0.f54205a
            java.lang.String r0 = r0.i()
            return r0
    }

    @androidx.annotation.Keep
    public java.lang.String getGmpAppId() {
            r0 = this;
            com.google.android.gms.measurement.AppMeasurement$a r0 = r0.f54205a
            java.lang.String r0 = r0.j()
            return r0
    }

    @androidx.annotation.Keep
    public int getMaxUserProperties(java.lang.String r1) {
            r0 = this;
            com.google.android.gms.measurement.AppMeasurement$a r0 = r0.f54205a
            int r0 = r0.n(r1)
            return r0
    }

    @androidx.annotation.Keep
    public java.util.Map<java.lang.String, java.lang.Object> getUserProperties(java.lang.String r1, java.lang.String r2, boolean r3) {
            r0 = this;
            com.google.android.gms.measurement.AppMeasurement$a r0 = r0.f54205a
            java.util.Map r0 = r0.t(r1, r2, r3)
            return r0
    }

    @androidx.annotation.Keep
    public void logEventInternal(java.lang.String r1, java.lang.String r2, android.os.Bundle r3) {
            r0 = this;
            com.google.android.gms.measurement.AppMeasurement$a r0 = r0.f54205a
            r0.r(r1, r2, r3)
            return
    }

    @androidx.annotation.Keep
    public void setConditionalUserProperty(com.google.android.gms.measurement.AppMeasurement.ConditionalUserProperty r5) {
            r4 = this;
            p283ne.C5538m.h(r5)
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = r5.mAppId
            if (r1 == 0) goto L11
            java.lang.String r2 = "app_id"
            r0.putString(r2, r1)
        L11:
            java.lang.String r1 = r5.mOrigin
            if (r1 == 0) goto L1a
            java.lang.String r2 = "origin"
            r0.putString(r2, r1)
        L1a:
            java.lang.String r1 = r5.mName
            if (r1 == 0) goto L23
            java.lang.String r2 = "name"
            r0.putString(r2, r1)
        L23:
            java.lang.Object r1 = r5.mValue
            if (r1 == 0) goto L2a
            B3.h.t(r0, r1)
        L2a:
            java.lang.String r1 = r5.mTriggerEventName
            if (r1 == 0) goto L33
            java.lang.String r2 = "trigger_event_name"
            r0.putString(r2, r1)
        L33:
            java.lang.String r1 = "trigger_timeout"
            long r2 = r5.mTriggerTimeout
            r0.putLong(r1, r2)
            java.lang.String r1 = r5.mTimedOutEventName
            if (r1 == 0) goto L43
            java.lang.String r2 = "timed_out_event_name"
            r0.putString(r2, r1)
        L43:
            android.os.Bundle r1 = r5.mTimedOutEventParams
            if (r1 == 0) goto L4c
            java.lang.String r2 = "timed_out_event_params"
            r0.putBundle(r2, r1)
        L4c:
            java.lang.String r1 = r5.mTriggeredEventName
            if (r1 == 0) goto L55
            java.lang.String r2 = "triggered_event_name"
            r0.putString(r2, r1)
        L55:
            android.os.Bundle r1 = r5.mTriggeredEventParams
            if (r1 == 0) goto L5e
            java.lang.String r2 = "triggered_event_params"
            r0.putBundle(r2, r1)
        L5e:
            java.lang.String r1 = "time_to_live"
            long r2 = r5.mTimeToLive
            r0.putLong(r1, r2)
            java.lang.String r1 = r5.mExpiredEventName
            if (r1 == 0) goto L6e
            java.lang.String r2 = "expired_event_name"
            r0.putString(r2, r1)
        L6e:
            android.os.Bundle r1 = r5.mExpiredEventParams
            if (r1 == 0) goto L77
            java.lang.String r2 = "expired_event_params"
            r0.putBundle(r2, r1)
        L77:
            java.lang.String r1 = "creation_timestamp"
            long r2 = r5.mCreationTimestamp
            r0.putLong(r1, r2)
            java.lang.String r1 = "active"
            boolean r2 = r5.mActive
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "triggered_timestamp"
            long r2 = r5.mTriggeredTimestamp
            r0.putLong(r1, r2)
            com.google.android.gms.measurement.AppMeasurement$a r4 = r4.f54205a
            r4.o(r0)
            return
    }
}
