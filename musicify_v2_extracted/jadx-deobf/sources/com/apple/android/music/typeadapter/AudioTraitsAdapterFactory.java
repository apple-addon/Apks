package com.apple.android.music.typeadapter;

import com.apple.android.music.model.AudioCapability;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.C19971b;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p149Gj.C1732w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\n\b\u0000\u0010\u0006*\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u0002H\u0006\u0018\u00010\u000bH\u0016¨\u0006\r"}, m26487d2 = {"Lcom/apple/android/music/typeadapter/AudioTraitsAdapterFactory;", "Lcom/google/gson/TypeAdapterFactory;", "<init>", "()V", "create", "Lcom/google/gson/TypeAdapter;", "T", "", "gson", "Lcom/google/gson/Gson;", "type", "Lcom/google/gson/reflect/TypeToken;", "AudioTraitsAdapter", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AudioTraitsAdapterFactory implements TypeAdapterFactory {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010\u0010J\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/typeadapter/AudioTraitsAdapterFactory$AudioTraitsAdapter;", "Lcom/google/gson/TypeAdapter;", "", "gson", "Lcom/google/gson/Gson;", "<init>", "(Lcom/google/gson/Gson;)V", "write", "", "out", "Lcom/google/gson/stream/JsonWriter;", "value", "(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Integer;)V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Integer;", "parseAudioTraits", "audioTraitFromCatalogAudioTrait", "Lcom/apple/android/music/model/AudioCapability;", "audioTrait", "", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class AudioTraitsAdapter extends TypeAdapter<Integer> {
        private final Gson gson;

        public AudioTraitsAdapter(Gson gson) {
            C19981l.m26525g(gson, "gson");
            this.gson = gson;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        private final AudioCapability audioTraitFromCatalogAudioTrait(String audioTrait) {
            String lowerCase = audioTrait.toLowerCase(Locale.ROOT);
            C19981l.m26524f(lowerCase, "toLowerCase(...)");
            switch (lowerCase.hashCode()) {
                case -2011652860:
                    if (lowerCase.equals("spatial")) {
                        return AudioCapability.Spatial;
                    }
                    break;
                case -1919475908:
                    if (lowerCase.equals("lossless")) {
                        return AudioCapability.Lossless;
                    }
                    break;
                case -1743413483:
                    if (lowerCase.equals("hi-res-lossless")) {
                        return AudioCapability.HiResLossless;
                    }
                    break;
                case -1604098754:
                    if (lowerCase.equals("surround")) {
                        return AudioCapability.Surround;
                    }
                    break;
                case 93145598:
                    if (lowerCase.equals("atmos")) {
                        return AudioCapability.DolbyAtmos;
                    }
                    break;
                case 1452092399:
                    if (lowerCase.equals("lossy-stereo")) {
                        return AudioCapability.StereoLossy;
                    }
                    break;
            }
            return AudioCapability.Undefined;
        }

        private final Integer parseAudioTraits(JsonReader reader) {
            if (!C1732w.m2979x(reader.peek().name(), "BEGIN_ARRAY", true)) {
                return (Integer) this.gson.fromJson(reader, Integer.TYPE);
            }
            String[] strArr = (String[]) this.gson.fromJson(reader, String[].class);
            int value = AudioCapability.Undefined.getValue();
            C19971b c19971bM1378s = C0748c.m1378s(strArr);
            while (c19971bM1378s.hasNext()) {
                value |= audioTraitFromCatalogAudioTrait((String) c19971bM1378s.next()).getValue();
            }
            return Integer.valueOf(value);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public Integer read(JsonReader reader) {
            if (reader != null) {
                return parseAudioTraits(reader);
            }
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter out, Integer value) throws IOException {
            if (value == null || out == null) {
                return;
            }
            out.value(value);
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
        C19981l.m26525g(gson, "gson");
        return new AudioTraitsAdapter(gson);
    }
}
