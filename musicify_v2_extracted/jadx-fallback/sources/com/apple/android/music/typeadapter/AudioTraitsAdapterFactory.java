package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\n\b\u0000\u0010\u0006*\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u0002H\u0006\u0018\u00010\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/apple/android/music/typeadapter/AudioTraitsAdapterFactory;", "Lcom/google/gson/TypeAdapterFactory;", "<init>", "()V", "create", "Lcom/google/gson/TypeAdapter;", "T", "", "gson", "Lcom/google/gson/Gson;", "type", "Lcom/google/gson/reflect/TypeToken;", "AudioTraitsAdapter", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioTraitsAdapterFactory implements com.google.gson.TypeAdapterFactory {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010\u0010J\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/typeadapter/AudioTraitsAdapterFactory$AudioTraitsAdapter;", "Lcom/google/gson/TypeAdapter;", "", "gson", "Lcom/google/gson/Gson;", "<init>", "(Lcom/google/gson/Gson;)V", "write", "", "out", "Lcom/google/gson/stream/JsonWriter;", "value", "(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Integer;)V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Integer;", "parseAudioTraits", "audioTraitFromCatalogAudioTrait", "Lcom/apple/android/music/model/AudioCapability;", "audioTrait", "", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AudioTraitsAdapter extends com.google.gson.TypeAdapter<java.lang.Integer> {
        private final com.google.gson.Gson gson;

        public AudioTraitsAdapter(com.google.gson.Gson r2) {
                r1 = this;
                java.lang.String r0 = "gson"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.gson = r2
                return
        }

        private final com.apple.android.music.model.AudioCapability audioTraitFromCatalogAudioTrait(java.lang.String r1) {
                r0 = this;
                java.util.Locale r0 = java.util.Locale.ROOT
                java.lang.String r0 = r1.toLowerCase(r0)
                java.lang.String r1 = "toLowerCase(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                int r1 = r0.hashCode()
                switch(r1) {
                    case -2011652860: goto L4f;
                    case -1919475908: goto L43;
                    case -1743413483: goto L37;
                    case -1604098754: goto L2b;
                    case 93145598: goto L1f;
                    case 1452092399: goto L13;
                    default: goto L12;
                }
            L12:
                goto L57
            L13:
                java.lang.String r1 = "lossy-stereo"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L1c
                goto L57
            L1c:
                com.apple.android.music.model.AudioCapability r0 = com.apple.android.music.model.AudioCapability.StereoLossy
                return r0
            L1f:
                java.lang.String r1 = "atmos"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L28
                goto L57
            L28:
                com.apple.android.music.model.AudioCapability r0 = com.apple.android.music.model.AudioCapability.DolbyAtmos
                return r0
            L2b:
                java.lang.String r1 = "surround"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L34
                goto L57
            L34:
                com.apple.android.music.model.AudioCapability r0 = com.apple.android.music.model.AudioCapability.Surround
                return r0
            L37:
                java.lang.String r1 = "hi-res-lossless"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L40
                goto L57
            L40:
                com.apple.android.music.model.AudioCapability r0 = com.apple.android.music.model.AudioCapability.HiResLossless
                return r0
            L43:
                java.lang.String r1 = "lossless"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L4c
                goto L57
            L4c:
                com.apple.android.music.model.AudioCapability r0 = com.apple.android.music.model.AudioCapability.Lossless
                return r0
            L4f:
                java.lang.String r1 = "spatial"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L5a
            L57:
                com.apple.android.music.model.AudioCapability r0 = com.apple.android.music.model.AudioCapability.Undefined
                return r0
            L5a:
                com.apple.android.music.model.AudioCapability r0 = com.apple.android.music.model.AudioCapability.Spatial
                return r0
        }

        private final java.lang.Integer parseAudioTraits(com.google.gson.stream.JsonReader r4) {
                r3 = this;
                com.google.gson.stream.JsonToken r0 = r4.peek()
                java.lang.String r0 = r0.name()
                java.lang.String r1 = "BEGIN_ARRAY"
                r2 = 1
                boolean r0 = Gj.w.x(r0, r1, r2)
                if (r0 == 0) goto L40
                com.google.gson.Gson r0 = r3.gson
                java.lang.Class<java.lang.String[]> r1 = java.lang.String[].class
                java.lang.Object r4 = r0.fromJson(r4, r1)
                java.lang.String[] r4 = (java.lang.String[]) r4
                com.apple.android.music.model.AudioCapability r0 = com.apple.android.music.model.AudioCapability.Undefined
                int r0 = r0.getValue()
                kotlin.jvm.internal.b r4 = D1.c.s(r4)
            L25:
                boolean r1 = r4.hasNext()
                if (r1 == 0) goto L3b
                java.lang.Object r1 = r4.next()
                java.lang.String r1 = (java.lang.String) r1
                com.apple.android.music.model.AudioCapability r1 = r3.audioTraitFromCatalogAudioTrait(r1)
                int r1 = r1.getValue()
                r0 = r0 | r1
                goto L25
            L3b:
                java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
                return r3
            L40:
                com.google.gson.Gson r3 = r3.gson
                java.lang.Class r0 = java.lang.Integer.TYPE
                java.lang.Object r3 = r3.fromJson(r4, r0)
                java.lang.Integer r3 = (java.lang.Integer) r3
                return r3
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public java.lang.Integer read(com.google.gson.stream.JsonReader r1) {
                r0 = this;
                if (r1 == 0) goto L7
                java.lang.Integer r0 = r0.parseAudioTraits(r1)
                return r0
            L7:
                r0 = 0
                return r0
        }

        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ java.lang.Integer read(com.google.gson.stream.JsonReader r1) {
                r0 = this;
                java.lang.Integer r0 = r0.read(r1)
                return r0
        }

        /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
        public void write2(com.google.gson.stream.JsonWriter r1, java.lang.Integer r2) {
                r0 = this;
                if (r2 == 0) goto L7
                if (r1 == 0) goto L7
                r1.value(r2)
            L7:
                return
        }

        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, java.lang.Integer r2) {
                r0 = this;
                java.lang.Integer r2 = (java.lang.Integer) r2
                r0.write2(r1, r2)
                return
        }
    }

    public AudioTraitsAdapterFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> com.google.gson.TypeAdapter<T> create(com.google.gson.Gson r1, com.google.gson.reflect.TypeToken<T> r2) {
            r0 = this;
            java.lang.String r0 = "gson"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.typeadapter.AudioTraitsAdapterFactory$AudioTraitsAdapter r0 = new com.apple.android.music.typeadapter.AudioTraitsAdapterFactory$AudioTraitsAdapter
            r0.<init>(r1)
            return r0
    }
}
