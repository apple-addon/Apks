package com.apple.android.music.mediaapi.repository;

import dk.InterfaceC18177e;
import fk.C18558k0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p025B3.C0230b;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002$%B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J$\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0015J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u0015¨\u0006&"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "", "", "offset", "limit", "<init>", "(II)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(IIILfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lek/b;Ldk/e;)V", "write$Self", "component1", "()I", "component2", "copy", "(II)Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getOffset", "getLimit", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class MediaApiPage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int DEFAULT_PAGE_LIMIT = 100;
    private final int limit;
    private final int offset;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiPage$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "serializer", "()Lbk/c;", "", "DEFAULT_PAGE_LIMIT", "I", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<MediaApiPage> serializer() {
            return MediaApiPage$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaApiPage() {
        int i10 = 0;
        this(i10, i10, 3, (C19976g) null);
    }

    public static /* synthetic */ MediaApiPage copy$default(MediaApiPage mediaApiPage, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = mediaApiPage.offset;
        }
        if ((i12 & 2) != 0) {
            i11 = mediaApiPage.limit;
        }
        return mediaApiPage.copy(i10, i11);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(MediaApiPage self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.offset != 0) {
            output.mo3433Y(0, self.offset, serialDesc);
        }
        if (!output.mo24452u0(serialDesc) && self.limit == 100) {
            return;
        }
        output.mo3433Y(1, self.limit, serialDesc);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getOffset() {
        return this.offset;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLimit() {
        return this.limit;
    }

    public final MediaApiPage copy(int offset, int limit) {
        return new MediaApiPage(offset, limit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaApiPage)) {
            return false;
        }
        MediaApiPage mediaApiPage = (MediaApiPage) other;
        return this.offset == mediaApiPage.offset && this.limit == mediaApiPage.limit;
    }

    public final int getLimit() {
        return this.limit;
    }

    public final int getOffset() {
        return this.offset;
    }

    public int hashCode() {
        return Integer.hashCode(this.limit) + (Integer.hashCode(this.offset) * 31);
    }

    public String toString() {
        return C0230b.m479a("MediaApiPage(offset=", this.offset, ", limit=", this.limit, ")");
    }

    public /* synthetic */ MediaApiPage(int i10, int i11, int i12, C18558k0 c18558k0) {
        this.offset = (i10 & 1) == 0 ? 0 : i11;
        if ((i10 & 2) == 0) {
            this.limit = 100;
        } else {
            this.limit = i12;
        }
    }

    public MediaApiPage(int i10, int i11) {
        this.offset = i10;
        this.limit = i11;
    }

    public /* synthetic */ MediaApiPage(int i10, int i11, int i12, C19976g c19976g) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 100 : i11);
    }
}
