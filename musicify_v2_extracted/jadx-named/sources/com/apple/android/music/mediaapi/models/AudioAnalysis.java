package com.apple.android.music.mediaapi.models;

import ai.C8538o;
import android.os.Bundle;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.BPM;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Key;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Loudness;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.model.CollectionItemView;
import fk.C18558k0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 J2\u00020\u0001:\u0002KJB\u0007¢\u0006\u0004\b\u0002\u0010\u0003Bµ\u0001\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0002\u0010\u001cJ'\u0010%\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0001¢\u0006\u0004\b#\u0010$J\u000f\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u0004\u0018\u00010&¢\u0006\u0004\b)\u0010(J\u000f\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u0004\u0018\u00010&¢\u0006\u0004\b0\u0010(J\u000f\u00101\u001a\u0004\u0018\u00010&¢\u0006\u0004\b1\u0010(J\u000f\u00102\u001a\u0004\u0018\u00010&¢\u0006\u0004\b2\u0010(J\u000f\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u0004\u0018\u000106¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u0004\u0018\u000109¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0004H\u0016¢\u0006\u0004\b?\u0010@J#\u0010E\u001a\u0004\u0018\u00010D2\b\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010C\u001a\u00020\u0015H\u0016¢\u0006\u0004\bE\u0010FJ\u0011\u0010G\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bG\u0010HJ\u0011\u0010I\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bI\u0010H¨\u0006L"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/AudioAnalysis;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "", "seen0", "", "id", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/AudioAnalysis;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;", "getEnergy", "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;", "getValence", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Loudness;", "getLoudness", "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Loudness;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;", "getBPM", "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;", "getAcousticness", "getDanceability", "getMelodicness", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;", "getBeats", "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Key;", "getKey", "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Key;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;", "getLoudnessCurve", "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;", "getFades", "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;", "getContentType", "()I", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "getSubtitle", "()Ljava/lang/String;", "getDescription", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class AudioAnalysis extends MediaEntity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/AudioAnalysis$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/AudioAnalysis;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<AudioAnalysis> serializer() {
            return AudioAnalysis$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ AudioAnalysis(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, C18558k0 c18558k0) {
        super(i10, str, str2, str3, str4, attributes, map, map2, meta, libraryAttributes, bool, bool2, str5, num, c18558k0);
    }

    public final MainBegEnding getAcousticness() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return attributes.getAcousticness();
        }
        return null;
    }

    public final BPM getBPM() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return attributes.getBpm();
        }
        return null;
    }

    public final Beats getBeats() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return attributes.getBeats();
        }
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        throw new C8538o("An operation is not implemented: Not yet implemented");
    }

    public final MainBegEnding getDanceability() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return attributes.getDanceability();
        }
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getDescription() {
        throw new C8538o("An operation is not implemented: Not yet implemented");
    }

    public final MainBegEnding getEnergy() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return attributes.getEnergy();
        }
        return null;
    }

    public final Fades getFades() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return attributes.getFades();
        }
        return null;
    }

    public final Key getKey() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return attributes.getKey();
        }
        return null;
    }

    public final Loudness getLoudness() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return attributes.getLoudness();
        }
        return null;
    }

    public final LoudnessCurve getLoudnessCurve() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return attributes.getLoudnessCurve();
        }
        return null;
    }

    public final MainBegEnding getMelodicness() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return attributes.getMelodicness();
        }
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getSubtitle() {
        throw new C8538o("An operation is not implemented: Not yet implemented");
    }

    public final MainBegEnding getValence() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return attributes.getValence();
        }
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        throw new C8538o("An operation is not implemented: Not yet implemented");
    }

    public AudioAnalysis() {
    }
}
