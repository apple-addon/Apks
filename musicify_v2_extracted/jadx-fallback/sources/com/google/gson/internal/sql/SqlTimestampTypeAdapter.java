package com.google.gson.internal.sql;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class SqlTimestampTypeAdapter extends com.google.gson.TypeAdapter<java.sql.Timestamp> {
    static final com.google.gson.TypeAdapterFactory FACTORY = null;
    private final com.google.gson.TypeAdapter<java.util.Date> dateTypeAdapter;


    static {
            com.google.gson.internal.sql.SqlTimestampTypeAdapter$1 r0 = new com.google.gson.internal.sql.SqlTimestampTypeAdapter$1
            r0.<init>()
            com.google.gson.internal.sql.SqlTimestampTypeAdapter.FACTORY = r0
            return
    }

    private SqlTimestampTypeAdapter(com.google.gson.TypeAdapter<java.util.Date> r1) {
            r0 = this;
            r0.<init>()
            r0.dateTypeAdapter = r1
            return
    }

    public /* synthetic */ SqlTimestampTypeAdapter(com.google.gson.TypeAdapter r1, com.google.gson.internal.sql.SqlTimestampTypeAdapter.AnonymousClass1 r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ java.sql.Timestamp read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.sql.Timestamp r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public java.sql.Timestamp read2(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            com.google.gson.TypeAdapter<java.util.Date> r2 = r2.dateTypeAdapter
            java.lang.Object r2 = r2.read(r3)
            java.util.Date r2 = (java.util.Date) r2
            if (r2 == 0) goto L14
            java.sql.Timestamp r3 = new java.sql.Timestamp
            long r0 = r2.getTime()
            r3.<init>(r0)
            return r3
        L14:
            r2 = 0
            return r2
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, java.sql.Timestamp r2) throws java.io.IOException {
            r0 = this;
            java.sql.Timestamp r2 = (java.sql.Timestamp) r2
            r0.write2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, java.sql.Timestamp r2) throws java.io.IOException {
            r0 = this;
            com.google.gson.TypeAdapter<java.util.Date> r0 = r0.dateTypeAdapter
            r0.write(r1, r2)
            return
    }
}
