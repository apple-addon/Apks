package com.google.gson.internal.bind;

import java.util.Date;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DefaultDateTypeAdapter<T extends java.util.Date> extends com.google.gson.TypeAdapter<T> {
    private static final java.lang.String SIMPLE_NAME = "DefaultDateTypeAdapter";
    private final java.util.List<java.text.DateFormat> dateFormats;
    private final com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType<T> dateType;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.DefaultDateTypeAdapter$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class DateType<T extends java.util.Date> {
        public static final com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType<java.util.Date> DATE = null;
        private final java.lang.Class<T> dateClass;


        static {
                com.google.gson.internal.bind.DefaultDateTypeAdapter$DateType$1 r0 = new com.google.gson.internal.bind.DefaultDateTypeAdapter$DateType$1
                java.lang.Class<java.util.Date> r1 = java.util.Date.class
                r0.<init>(r1)
                com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType.DATE = r0
                return
        }

        public DateType(java.lang.Class<T> r1) {
                r0 = this;
                r0.<init>()
                r0.dateClass = r1
                return
        }

        private com.google.gson.TypeAdapterFactory createFactory(com.google.gson.internal.bind.DefaultDateTypeAdapter<T> r1) {
                r0 = this;
                java.lang.Class<T extends java.util.Date> r0 = r0.dateClass
                com.google.gson.TypeAdapterFactory r0 = com.google.gson.internal.bind.TypeAdapters.newFactory(r0, r1)
                return r0
        }

        public final com.google.gson.TypeAdapterFactory createAdapterFactory(int r3) {
                r2 = this;
                com.google.gson.internal.bind.DefaultDateTypeAdapter r0 = new com.google.gson.internal.bind.DefaultDateTypeAdapter
                r1 = 0
                r0.<init>(r2, r3, r1)
                com.google.gson.TypeAdapterFactory r2 = r2.createFactory(r0)
                return r2
        }

        public final com.google.gson.TypeAdapterFactory createAdapterFactory(int r3, int r4) {
                r2 = this;
                com.google.gson.internal.bind.DefaultDateTypeAdapter r0 = new com.google.gson.internal.bind.DefaultDateTypeAdapter
                r1 = 0
                r0.<init>(r2, r3, r4, r1)
                com.google.gson.TypeAdapterFactory r2 = r2.createFactory(r0)
                return r2
        }

        public final com.google.gson.TypeAdapterFactory createAdapterFactory(java.lang.String r3) {
                r2 = this;
                com.google.gson.internal.bind.DefaultDateTypeAdapter r0 = new com.google.gson.internal.bind.DefaultDateTypeAdapter
                r1 = 0
                r0.<init>(r2, r3, r1)
                com.google.gson.TypeAdapterFactory r2 = r2.createFactory(r0)
                return r2
        }

        public final com.google.gson.TypeAdapterFactory createDefaultsAdapterFactory() {
                r3 = this;
                com.google.gson.internal.bind.DefaultDateTypeAdapter r0 = new com.google.gson.internal.bind.DefaultDateTypeAdapter
                r1 = 2
                r2 = 0
                r0.<init>(r3, r1, r1, r2)
                com.google.gson.TypeAdapterFactory r3 = r3.createFactory(r0)
                return r3
        }

        public abstract T deserialize(java.util.Date r1);
    }

    private DefaultDateTypeAdapter(com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType<T> r2, int r3) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.dateFormats = r0
            java.util.Objects.requireNonNull(r2)
            r1.dateType = r2
            java.util.Locale r1 = java.util.Locale.US
            java.text.DateFormat r2 = java.text.DateFormat.getDateInstance(r3, r1)
            r0.add(r2)
            java.util.Locale r2 = java.util.Locale.getDefault()
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L29
            java.text.DateFormat r1 = java.text.DateFormat.getDateInstance(r3)
            r0.add(r1)
        L29:
            boolean r1 = com.google.gson.internal.JavaVersion.isJava9OrLater()
            if (r1 == 0) goto L36
            java.text.DateFormat r1 = com.google.gson.internal.PreJava9DateFormatProvider.getUSDateFormat(r3)
            r0.add(r1)
        L36:
            return
    }

    private DefaultDateTypeAdapter(com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType<T> r2, int r3, int r4) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.dateFormats = r0
            java.util.Objects.requireNonNull(r2)
            r1.dateType = r2
            java.util.Locale r1 = java.util.Locale.US
            java.text.DateFormat r2 = java.text.DateFormat.getDateTimeInstance(r3, r4, r1)
            r0.add(r2)
            java.util.Locale r2 = java.util.Locale.getDefault()
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L29
            java.text.DateFormat r1 = java.text.DateFormat.getDateTimeInstance(r3, r4)
            r0.add(r1)
        L29:
            boolean r1 = com.google.gson.internal.JavaVersion.isJava9OrLater()
            if (r1 == 0) goto L36
            java.text.DateFormat r1 = com.google.gson.internal.PreJava9DateFormatProvider.getUSDateTimeFormat(r3, r4)
            r0.add(r1)
        L36:
            return
    }

    public /* synthetic */ DefaultDateTypeAdapter(com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType r1, int r2, int r3, com.google.gson.internal.bind.DefaultDateTypeAdapter.AnonymousClass1 r4) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    public /* synthetic */ DefaultDateTypeAdapter(com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType r1, int r2, com.google.gson.internal.bind.DefaultDateTypeAdapter.AnonymousClass1 r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    private DefaultDateTypeAdapter(com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType<T> r2, java.lang.String r3) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.dateFormats = r0
            java.util.Objects.requireNonNull(r2)
            r1.dateType = r2
            java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat
            java.util.Locale r2 = java.util.Locale.US
            r1.<init>(r3, r2)
            r0.add(r1)
            java.util.Locale r1 = java.util.Locale.getDefault()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L2b
            java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat
            r1.<init>(r3)
            r0.add(r1)
        L2b:
            return
    }

    public /* synthetic */ DefaultDateTypeAdapter(com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType r1, java.lang.String r2, com.google.gson.internal.bind.DefaultDateTypeAdapter.AnonymousClass1 r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    private java.util.Date deserializeToDate(com.google.gson.stream.JsonReader r5) throws java.io.IOException {
            r4 = this;
            java.lang.String r0 = r5.nextString()
            java.util.List<java.text.DateFormat> r1 = r4.dateFormats
            monitor-enter(r1)
            java.util.List<java.text.DateFormat> r4 = r4.dateFormats     // Catch: java.lang.Throwable -> L1f
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L1f
        Ld:
            boolean r2 = r4.hasNext()     // Catch: java.lang.Throwable -> L1f
            if (r2 == 0) goto L21
            java.lang.Object r2 = r4.next()     // Catch: java.lang.Throwable -> L1f
            java.text.DateFormat r2 = (java.text.DateFormat) r2     // Catch: java.lang.Throwable -> L1f
            java.util.Date r4 = r2.parse(r0)     // Catch: java.text.ParseException -> Ld java.lang.Throwable -> L1f
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1f
            return r4
        L1f:
            r4 = move-exception
            goto L47
        L21:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1f
            java.text.ParsePosition r4 = new java.text.ParsePosition     // Catch: java.text.ParseException -> L2d
            r1 = 0
            r4.<init>(r1)     // Catch: java.text.ParseException -> L2d
            java.util.Date r4 = com.google.gson.internal.bind.util.ISO8601Utils.parse(r0, r4)     // Catch: java.text.ParseException -> L2d
            return r4
        L2d:
            r4 = move-exception
            com.google.gson.JsonSyntaxException r1 = new com.google.gson.JsonSyntaxException
            java.lang.String r2 = "Failed parsing '"
            java.lang.String r3 = "' as Date; at path "
            java.lang.StringBuilder r0 = H.C1151a.h(r2, r0, r3)
            java.lang.String r5 = r5.getPreviousPath()
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r1.<init>(r5, r4)
            throw r1
        L47:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1f
            throw r4
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ java.lang.Object read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.util.Date r0 = r0.read(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    public T read(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            com.google.gson.stream.JsonToken r0 = r3.peek()
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NULL
            if (r0 != r1) goto Ld
            r3.nextNull()
            r2 = 0
            return r2
        Ld:
            java.util.Date r3 = r2.deserializeToDate(r3)
            com.google.gson.internal.bind.DefaultDateTypeAdapter$DateType<T extends java.util.Date> r2 = r2.dateType
            java.util.Date r2 = r2.deserialize(r3)
            return r2
    }

    public java.lang.String toString() {
            r3 = this;
            java.util.List<java.text.DateFormat> r3 = r3.dateFormats
            r0 = 0
            java.lang.Object r3 = r3.get(r0)
            java.text.DateFormat r3 = (java.text.DateFormat) r3
            boolean r0 = r3 instanceof java.text.SimpleDateFormat
            r1 = 41
            java.lang.String r2 = "DefaultDateTypeAdapter("
            if (r0 == 0) goto L27
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            java.text.SimpleDateFormat r3 = (java.text.SimpleDateFormat) r3
            java.lang.String r3 = r3.toPattern()
            r0.append(r3)
            r0.append(r1)
            java.lang.String r3 = r0.toString()
            return r3
        L27:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r0.append(r3)
            r0.append(r1)
            java.lang.String r3 = r0.toString()
            return r3
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, java.lang.Object r2) throws java.io.IOException {
            r0 = this;
            java.util.Date r2 = (java.util.Date) r2
            r0.write(r1, r2)
            return
    }

    public void write(com.google.gson.stream.JsonWriter r3, java.util.Date r4) throws java.io.IOException {
            r2 = this;
            if (r4 != 0) goto L6
            r3.nullValue()
            return
        L6:
            java.util.List<java.text.DateFormat> r0 = r2.dateFormats
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            java.text.DateFormat r0 = (java.text.DateFormat) r0
            java.util.List<java.text.DateFormat> r2 = r2.dateFormats
            monitor-enter(r2)
            java.lang.String r4 = r0.format(r4)     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1b
            r3.value(r4)
            return
        L1b:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1b
            throw r3
    }
}
