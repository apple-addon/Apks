package com.google.gson.internal.sql;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class SqlDateTypeAdapter extends com.google.gson.TypeAdapter<java.sql.Date> {
    static final com.google.gson.TypeAdapterFactory FACTORY = null;
    private final java.text.DateFormat format;


    static {
            com.google.gson.internal.sql.SqlDateTypeAdapter$1 r0 = new com.google.gson.internal.sql.SqlDateTypeAdapter$1
            r0.<init>()
            com.google.gson.internal.sql.SqlDateTypeAdapter.FACTORY = r0
            return
    }

    private SqlDateTypeAdapter() {
            r2 = this;
            r2.<init>()
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "MMM d, yyyy"
            r0.<init>(r1)
            r2.format = r0
            return
    }

    public /* synthetic */ SqlDateTypeAdapter(com.google.gson.internal.sql.SqlDateTypeAdapter.AnonymousClass1 r1) {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ java.sql.Date read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.sql.Date r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public java.sql.Date read2(com.google.gson.stream.JsonReader r5) throws java.io.IOException {
            r4 = this;
            com.google.gson.stream.JsonToken r0 = r5.peek()
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NULL
            if (r0 != r1) goto Ld
            r5.nextNull()
            r4 = 0
            return r4
        Ld:
            java.lang.String r0 = r5.nextString()
            monitor-enter(r4)     // Catch: java.text.ParseException -> L23
            java.text.DateFormat r1 = r4.format     // Catch: java.lang.Throwable -> L25
            java.util.Date r1 = r1.parse(r0)     // Catch: java.lang.Throwable -> L25
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L25
            java.sql.Date r4 = new java.sql.Date     // Catch: java.text.ParseException -> L23
            long r1 = r1.getTime()     // Catch: java.text.ParseException -> L23
            r4.<init>(r1)     // Catch: java.text.ParseException -> L23
            return r4
        L23:
            r4 = move-exception
            goto L28
        L25:
            r1 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L25
            throw r1     // Catch: java.text.ParseException -> L23
        L28:
            com.google.gson.JsonSyntaxException r1 = new com.google.gson.JsonSyntaxException
            java.lang.String r2 = "Failed parsing '"
            java.lang.String r3 = "' as SQL Date; at path "
            java.lang.StringBuilder r0 = H.C1151a.h(r2, r0, r3)
            java.lang.String r5 = r5.getPreviousPath()
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r1.<init>(r5, r4)
            throw r1
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, java.sql.Date r2) throws java.io.IOException {
            r0 = this;
            java.sql.Date r2 = (java.sql.Date) r2
            r0.write2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r2, java.sql.Date r3) throws java.io.IOException {
            r1 = this;
            if (r3 != 0) goto L6
            r2.nullValue()
            return
        L6:
            monitor-enter(r1)
            java.text.DateFormat r0 = r1.format     // Catch: java.lang.Throwable -> L12
            java.lang.String r3 = r0.format(r3)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            r2.value(r3)
            return
        L12:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            throw r2
    }
}
