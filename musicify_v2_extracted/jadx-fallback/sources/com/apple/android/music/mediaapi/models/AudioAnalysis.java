package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 J2\u00020\u0001:\u0002KJB\u0007¢\u0006\u0004\b\u0002\u0010\u0003Bµ\u0001\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0002\u0010\u001cJ'\u0010%\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0001¢\u0006\u0004\b#\u0010$J\u000f\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u0004\u0018\u00010&¢\u0006\u0004\b)\u0010(J\u000f\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u0004\u0018\u00010&¢\u0006\u0004\b0\u0010(J\u000f\u00101\u001a\u0004\u0018\u00010&¢\u0006\u0004\b1\u0010(J\u000f\u00102\u001a\u0004\u0018\u00010&¢\u0006\u0004\b2\u0010(J\u000f\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u0004\u0018\u000106¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u0004\u0018\u000109¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0004H\u0016¢\u0006\u0004\b?\u0010@J#\u0010E\u001a\u0004\u0018\u00010D2\b\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010C\u001a\u00020\u0015H\u0016¢\u0006\u0004\bE\u0010FJ\u0011\u0010G\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bG\u0010HJ\u0011\u0010I\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bI\u0010H¨\u0006L"}, d2 = {"Lcom/apple/android/music/mediaapi/models/AudioAnalysis;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "", "seen0", "", "id", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/AudioAnalysis;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;", "getEnergy", "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;", "getValence", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Loudness;", "getLoudness", "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Loudness;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;", "getBPM", "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;", "getAcousticness", "getDanceability", "getMelodicness", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;", "getBeats", "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Key;", "getKey", "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Key;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;", "getLoudnessCurve", "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;", "getFades", "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;", "getContentType", "()I", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "getSubtitle", "()Ljava/lang/String;", "getDescription", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class AudioAnalysis extends com.apple.android.music.mediaapi.models.MediaEntity {
    public static final com.apple.android.music.mediaapi.models.AudioAnalysis.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/AudioAnalysis$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/AudioAnalysis;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.mediaapi.models.AudioAnalysis> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.AudioAnalysis$$serializer r0 = com.apple.android.music.mediaapi.models.AudioAnalysis$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.AudioAnalysis$Companion r0 = new com.apple.android.music.mediaapi.models.AudioAnalysis$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.AudioAnalysis.Companion = r0
            return
    }

    public AudioAnalysis() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ AudioAnalysis(int r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.mediaapi.models.internals.Attributes r6, java.util.Map r7, java.util.Map r8, com.apple.android.music.mediaapi.models.internals.Meta r9, com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10, java.lang.Boolean r11, java.lang.Boolean r12, java.lang.String r13, java.lang.Integer r14, fk.k0 r15) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.AudioAnalysis r0, ek.b r1, p088dk.e r2) {
            com.apple.android.music.mediaapi.models.MediaEntity.write$Self(r0, r1, r2)
            return
    }

    public final com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding getAcousticness() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding r0 = r0.getAcousticness()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final com.apple.android.music.mediaapi.models.audioanalysis.attributes.BPM getBPM() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.BPM r0 = r0.getBpm()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats getBeats() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats r0 = r0.getBeats()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r1 = this;
            ai.o r1 = new ai.o
            java.lang.String r0 = "An operation is not implemented: Not yet implemented"
            r1.<init>(r0)
            throw r1
    }

    public final com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding getDanceability() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding r0 = r0.getDanceability()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getDescription() {
            r1 = this;
            ai.o r1 = new ai.o
            java.lang.String r0 = "An operation is not implemented: Not yet implemented"
            r1.<init>(r0)
            throw r1
    }

    public final com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding getEnergy() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding r0 = r0.getEnergy()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades getFades() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades r0 = r0.getFades()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final com.apple.android.music.mediaapi.models.audioanalysis.attributes.Key getKey() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Key r0 = r0.getKey()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final com.apple.android.music.mediaapi.models.audioanalysis.attributes.Loudness getLoudness() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Loudness r0 = r0.getLoudness()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve getLoudnessCurve() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve r0 = r0.getLoudnessCurve()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding getMelodicness() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding r0 = r0.getMelodicness()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getSubtitle() {
            r1 = this;
            ai.o r1 = new ai.o
            java.lang.String r0 = "An operation is not implemented: Not yet implemented"
            r1.<init>(r0)
            throw r1
    }

    public final com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding getValence() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding r0 = r0.getValence()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public com.apple.android.music.model.CollectionItemView toCollectionItemView(android.os.Bundle r1, boolean r2) {
            r0 = this;
            ai.o r0 = new ai.o
            java.lang.String r1 = "An operation is not implemented: Not yet implemented"
            r0.<init>(r1)
            throw r0
    }
}
