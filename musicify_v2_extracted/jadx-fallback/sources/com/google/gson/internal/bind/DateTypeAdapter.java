package com.google.gson.internal.bind;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DateTypeAdapter extends com.google.gson.TypeAdapter<java.util.Date> {
    public static final com.google.gson.TypeAdapterFactory FACTORY = null;
    private final java.util.List<java.text.DateFormat> dateFormats;


    static {
            com.google.gson.internal.bind.DateTypeAdapter$1 r0 = new com.google.gson.internal.bind.DateTypeAdapter$1
            r0.<init>()
            com.google.gson.internal.bind.DateTypeAdapter.FACTORY = r0
            return
    }

    public DateTypeAdapter() {
            r3 = this;
            r3.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.dateFormats = r0
            java.util.Locale r3 = java.util.Locale.US
            r1 = 2
            java.text.DateFormat r2 = java.text.DateFormat.getDateTimeInstance(r1, r1, r3)
            r0.add(r2)
            java.util.Locale r2 = java.util.Locale.getDefault()
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L25
            java.text.DateFormat r3 = java.text.DateFormat.getDateTimeInstance(r1, r1)
            r0.add(r3)
        L25:
            boolean r3 = com.google.gson.internal.JavaVersion.isJava9OrLater()
            if (r3 == 0) goto L32
            java.text.DateFormat r3 = com.google.gson.internal.PreJava9DateFormatProvider.getUSDateTimeFormat(r1, r1)
            r0.add(r3)
        L32:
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
    public /* bridge */ /* synthetic */ java.util.Date read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.util.Date r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public java.util.Date read2(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            com.google.gson.stream.JsonToken r0 = r3.peek()
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NULL
            if (r0 != r1) goto Ld
            r3.nextNull()
            r2 = 0
            return r2
        Ld:
            java.util.Date r2 = r2.deserializeToDate(r3)
            return r2
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, java.util.Date r2) throws java.io.IOException {
            r0 = this;
            java.util.Date r2 = (java.util.Date) r2
            r0.write2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r3, java.util.Date r4) throws java.io.IOException {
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
