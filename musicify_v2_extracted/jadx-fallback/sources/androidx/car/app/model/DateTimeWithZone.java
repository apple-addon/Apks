package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class DateTimeWithZone {
    private static final long MAX_ZONE_OFFSET_SECONDS = 0;
    private final long mTimeSinceEpochMillis;
    private final int mZoneOffsetSeconds;
    private final java.lang.String mZoneShortName;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static androidx.car.app.model.DateTimeWithZone a(java.time.ZonedDateTime r5) {
                java.util.Objects.requireNonNull(r5)
                java.time.LocalDateTime r0 = r5.toLocalDateTime()
                java.time.ZoneId r5 = r5.getZone()
                java.time.zone.ZoneRules r1 = r5.getRules()
                java.time.ZoneOffset r1 = r1.getOffset(r0)
                java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.SECONDS
                long r3 = r0.toEpochSecond(r1)
                long r2 = r2.toMillis(r3)
                int r0 = r1.getTotalSeconds()
                java.time.format.TextStyle r1 = java.time.format.TextStyle.SHORT
                java.util.Locale r4 = java.util.Locale.getDefault()
                java.lang.String r5 = r5.getDisplayName(r1, r4)
                androidx.car.app.model.DateTimeWithZone r5 = androidx.car.app.model.DateTimeWithZone.create(r2, r0, r5)
                return r5
        }
    }

    static {
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.HOURS
            r1 = 1
            long r0 = r0.toSeconds(r1)
            r2 = 18
            long r0 = r0 * r2
            androidx.car.app.model.DateTimeWithZone.MAX_ZONE_OFFSET_SECONDS = r0
            return
    }

    private DateTimeWithZone() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.mTimeSinceEpochMillis = r0
            r0 = 0
            r2.mZoneOffsetSeconds = r0
            r0 = 0
            r2.mZoneShortName = r0
            return
    }

    private DateTimeWithZone(long r1, int r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.mTimeSinceEpochMillis = r1
            r0.mZoneOffsetSeconds = r3
            r0.mZoneShortName = r4
            return
    }

    public static androidx.car.app.model.DateTimeWithZone create(long r4, int r6, java.lang.String r7) {
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L30
            int r0 = java.lang.Math.abs(r6)
            long r0 = (long) r0
            long r2 = androidx.car.app.model.DateTimeWithZone.MAX_ZONE_OFFSET_SECONDS
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L28
            java.util.Objects.requireNonNull(r7)
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto L20
            androidx.car.app.model.DateTimeWithZone r0 = new androidx.car.app.model.DateTimeWithZone
            r0.<init>(r4, r6, r7)
            return r0
        L20:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "The time zone short name can not be null or empty"
            r4.<init>(r5)
            throw r4
        L28:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Zone offset not in valid range: -18:00 to +18:00"
            r4.<init>(r5)
            throw r4
        L30:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Time since epoch must be greater than or equal to zero"
            r4.<init>(r5)
            throw r4
    }

    public static androidx.car.app.model.DateTimeWithZone create(long r3, java.util.TimeZone r5) {
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 < 0) goto L1f
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.Objects.requireNonNull(r5)
            int r1 = r5.getOffset(r3)
            long r1 = (long) r1
            long r0 = r0.toSeconds(r1)
            int r0 = (int) r0
            r1 = 0
            java.lang.String r5 = r5.getDisplayName(r1, r1)
            androidx.car.app.model.DateTimeWithZone r3 = create(r3, r0, r5)
            return r3
        L1f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "timeSinceEpochMillis must be greater than or equal to zero"
            r3.<init>(r4)
            throw r3
    }

    public static androidx.car.app.model.DateTimeWithZone create(java.time.ZonedDateTime r0) {
            androidx.car.app.model.DateTimeWithZone r0 = androidx.car.app.model.DateTimeWithZone.a.a(r0)
            return r0
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.car.app.model.DateTimeWithZone
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.DateTimeWithZone r8 = (androidx.car.app.model.DateTimeWithZone) r8
            long r3 = r7.mTimeSinceEpochMillis
            long r5 = r8.mTimeSinceEpochMillis
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L25
            int r1 = r7.mZoneOffsetSeconds
            int r3 = r8.mZoneOffsetSeconds
            if (r1 != r3) goto L25
            java.lang.String r7 = r7.mZoneShortName
            java.lang.String r8 = r8.mZoneShortName
            boolean r7 = java.util.Objects.equals(r7, r8)
            if (r7 == 0) goto L25
            return r0
        L25:
            return r2
    }

    public long getTimeSinceEpochMillis() {
            r2 = this;
            long r0 = r2.mTimeSinceEpochMillis
            return r0
    }

    @android.annotation.SuppressLint({"MethodNameUnits"})
    public int getZoneOffsetSeconds() {
            r0 = this;
            int r0 = r0.mZoneOffsetSeconds
            return r0
    }

    public java.lang.String getZoneShortName() {
            r0 = this;
            java.lang.String r0 = r0.mZoneShortName
            return r0
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.mTimeSinceEpochMillis
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            int r1 = r2.mZoneOffsetSeconds
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = r2.mZoneShortName
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r1, r2}
            int r2 = java.util.Objects.hash(r2)
            return r2
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[time since epoch (ms): "
            r0.<init>(r1)
            long r1 = r4.mTimeSinceEpochMillis
            r0.append(r1)
            java.lang.String r1 = "( "
            r0.append(r1)
            java.util.Date r1 = new java.util.Date
            long r2 = r4.mTimeSinceEpochMillis
            r1.<init>(r2)
            r0.append(r1)
            java.lang.String r1 = ")  zone offset (s): "
            r0.append(r1)
            int r1 = r4.mZoneOffsetSeconds
            r0.append(r1)
            java.lang.String r1 = ", zone: "
            r0.append(r1)
            java.lang.String r4 = r4.mZoneShortName
            java.lang.String r1 = "]"
            java.lang.String r4 = J3.B.a(r0, r4, r1)
            return r4
    }
}
