package com.apple.android.music.mediaapi.models.anthem;

import dk.InterfaceC18177e;
import fk.C18545e;
import fk.C18558k0;
import fk.C18566o0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002#\"B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nB5\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR+\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0019\u0012\u0004\b \u0010!\u001a\u0004\b\u001f\u0010\u001b¨\u0006$"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;", "", "", "name", "Ljava/util/ArrayList;", "Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;", "Lkotlin/collections/ArrayList;", "tracks", "versionHash", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/ArrayList;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "Ljava/util/ArrayList;", "getTracks", "()Ljava/util/ArrayList;", "getVersionHash", "getVersionHash$annotations", "()V", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class InitializeActionAnthem {
    private final String name;
    private final ArrayList<AnthemTrack> tracks;
    private final String versionHash;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, new C18545e(AnthemTrack$$serializer.INSTANCE)};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<InitializeActionAnthem> serializer() {
            return InitializeActionAnthem$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public InitializeActionAnthem() {
        this(null, null, null, 7, null);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(InitializeActionAnthem self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.name != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.name);
        }
        if (!output.mo24452u0(serialDesc) && C19981l.m26521c(self.tracks, new ArrayList())) {
            return;
        }
        output.mo3434Z(serialDesc, 1, interfaceC10091cArr[1], self.tracks);
    }

    public final String getName() {
        return this.name;
    }

    public final ArrayList<AnthemTrack> getTracks() {
        return this.tracks;
    }

    public final String getVersionHash() {
        return this.versionHash;
    }

    public /* synthetic */ InitializeActionAnthem(int i10, String str, ArrayList arrayList, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.name = null;
        } else {
            this.name = str;
        }
        if ((i10 & 2) == 0) {
            this.tracks = new ArrayList<>();
        } else {
            this.tracks = arrayList;
        }
        this.versionHash = null;
    }

    public InitializeActionAnthem(String str, ArrayList<AnthemTrack> arrayList, String str2) {
        this.name = str;
        this.tracks = arrayList;
        this.versionHash = str2;
    }

    public /* synthetic */ InitializeActionAnthem(String str, ArrayList arrayList, String str2, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? new ArrayList() : arrayList, (i10 & 4) != 0 ? null : str2);
    }

    public static /* synthetic */ void getVersionHash$annotations() {
    }
}
