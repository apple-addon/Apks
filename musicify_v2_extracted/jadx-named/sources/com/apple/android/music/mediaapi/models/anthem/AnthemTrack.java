package com.apple.android.music.mediaapi.models.anthem;

import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18566o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p210Ji.C2933e;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001fB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u0017\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001a\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019¨\u0006!"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;", "", "", "catalogId", "libraryId", "itemUUID", "positionUUID", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getCatalogId", "()Ljava/lang/String;", "getLibraryId", "getLibraryId$annotations", "()V", "getItemUUID", "getPositionUUID", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class AnthemTrack {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String catalogId;
    private final String itemUUID;
    private final String libraryId;
    private final String positionUUID;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<AnthemTrack> serializer() {
            return AnthemTrack$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ AnthemTrack(int i10, String str, String str2, String str3, String str4, C18558k0 c18558k0) {
        if (13 != (i10 & 13)) {
            C2933e.m4762h(i10, 13, AnthemTrack$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.catalogId = str;
        if ((i10 & 2) == 0) {
            this.libraryId = null;
        } else {
            this.libraryId = str2;
        }
        this.itemUUID = str3;
        this.positionUUID = str4;
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(AnthemTrack self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        output.mo3460w0(serialDesc, 0, self.catalogId);
        String str = self.libraryId;
        if (str != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, str);
        }
        C18566o0 c18566o0 = C18566o0.f59891a;
        output.mo3434Z(serialDesc, 2, c18566o0, self.itemUUID);
        output.mo3434Z(serialDesc, 3, c18566o0, self.positionUUID);
    }

    public final String getCatalogId() {
        return this.catalogId;
    }

    public final String getItemUUID() {
        return this.itemUUID;
    }

    public final String getLibraryId() {
        return this.libraryId;
    }

    public final String getPositionUUID() {
        return this.positionUUID;
    }

    public AnthemTrack(String catalogId, String str, String str2, String str3) {
        C19981l.m26525g(catalogId, "catalogId");
        this.catalogId = catalogId;
        this.libraryId = str;
        this.itemUUID = str2;
        this.positionUUID = str3;
    }

    public /* synthetic */ AnthemTrack(String str, String str2, String str3, String str4, int i10, C19976g c19976g) {
        this(str, (i10 & 2) != 0 ? null : str2, str3, str4);
    }

    public static /* synthetic */ void getLibraryId$annotations() {
    }
}
