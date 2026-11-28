package com.apple.android.music.typeadapter;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ReleaseDateTypeAdapter extends TypeAdapter<Date> {
    public static final DateFormat FORMAT = new SimpleDateFormat("yyyy-MM-dd");
    private static final DateFormat FORMAT_2 = new SimpleDateFormat("yyyy-MM");
    private static final DateFormat FORMAT_3 = new SimpleDateFormat("yyyy");
    private static String TAG = "ReleaseDateTypeAdapter";

    @Override // com.google.gson.TypeAdapter
    public Date read(JsonReader jsonReader) throws IOException {
        String strNextOptionalString = TypeAdapterUtil.nextOptionalString(jsonReader);
        if (strNextOptionalString != null && !strNextOptionalString.isEmpty()) {
            try {
                try {
                    try {
                        return FORMAT.parse(strNextOptionalString);
                    } catch (ParseException unused) {
                    }
                } catch (ParseException unused2) {
                    return FORMAT_3.parse(strNextOptionalString);
                }
            } catch (ParseException unused3) {
                return FORMAT_2.parse(strNextOptionalString);
            } catch (Exception unused4) {
                return null;
            }
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Date date) throws IOException {
        try {
            jsonWriter.value(FORMAT.format(date));
        } catch (Exception e10) {
            e10.getMessage();
        }
    }
}
