package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ReleaseDateTypeAdapter extends com.google.gson.TypeAdapter<java.util.Date> {
    public static final java.text.DateFormat FORMAT = null;
    private static final java.text.DateFormat FORMAT_2 = null;
    private static final java.text.DateFormat FORMAT_3 = null;
    private static java.lang.String TAG = "ReleaseDateTypeAdapter";

    static {
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "yyyy-MM-dd"
            r0.<init>(r1)
            com.apple.android.music.typeadapter.ReleaseDateTypeAdapter.FORMAT = r0
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "yyyy-MM"
            r0.<init>(r1)
            com.apple.android.music.typeadapter.ReleaseDateTypeAdapter.FORMAT_2 = r0
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "yyyy"
            r0.<init>(r1)
            com.apple.android.music.typeadapter.ReleaseDateTypeAdapter.FORMAT_3 = r0
            return
    }

    public ReleaseDateTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ java.util.Date read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.util.Date r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public java.util.Date read2(com.google.gson.stream.JsonReader r2) throws java.io.IOException {
            r1 = this;
            java.lang.String r1 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r2)
            r2 = 0
            if (r1 == 0) goto L24
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Le
            goto L24
        Le:
            java.text.DateFormat r0 = com.apple.android.music.typeadapter.ReleaseDateTypeAdapter.FORMAT     // Catch: java.lang.Exception -> L15 java.text.ParseException -> L16
            java.util.Date r1 = r0.parse(r1)     // Catch: java.lang.Exception -> L15 java.text.ParseException -> L16
            return r1
        L15:
            return r2
        L16:
            java.text.DateFormat r0 = com.apple.android.music.typeadapter.ReleaseDateTypeAdapter.FORMAT_2     // Catch: java.text.ParseException -> L1d
            java.util.Date r1 = r0.parse(r1)     // Catch: java.text.ParseException -> L1d
            return r1
        L1d:
            java.text.DateFormat r0 = com.apple.android.music.typeadapter.ReleaseDateTypeAdapter.FORMAT_3     // Catch: java.text.ParseException -> L24
            java.util.Date r1 = r0.parse(r1)     // Catch: java.text.ParseException -> L24
            return r1
        L24:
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
    public void write2(com.google.gson.stream.JsonWriter r1, java.util.Date r2) throws java.io.IOException {
            r0 = this;
            java.text.DateFormat r0 = com.apple.android.music.typeadapter.ReleaseDateTypeAdapter.FORMAT     // Catch: java.lang.Exception -> La
            java.lang.String r0 = r0.format(r2)     // Catch: java.lang.Exception -> La
            r1.value(r0)     // Catch: java.lang.Exception -> La
            return
        La:
            r0 = move-exception
            r0.getMessage()
            return
    }
}
