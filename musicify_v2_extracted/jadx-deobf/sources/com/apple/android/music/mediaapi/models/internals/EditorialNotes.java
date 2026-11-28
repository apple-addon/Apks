package com.apple.android.music.mediaapi.models.internals;

import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p660gk.InterfaceC18827v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001fB7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u0017\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001a\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019¨\u0006!"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;", "Ljava/io/Serializable;", "", "name", "standard", "short", "tagline", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "getStandard", "getStandard$annotations", "()V", "getShort", "getTagline", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class EditorialNotes implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String name;
    private final String short;
    private final String standard;
    private final String tagline;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<EditorialNotes> serializer() {
            return EditorialNotes$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public EditorialNotes() {
        this((String) null, (String) null, (String) null, (String) null, 15, (C19976g) null);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(EditorialNotes self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.name != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.name);
        }
        if (output.mo24452u0(serialDesc) || self.standard != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.standard);
        }
        if (output.mo24452u0(serialDesc) || self.short != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.short);
        }
        if (!output.mo24452u0(serialDesc) && self.tagline == null) {
            return;
        }
        output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.tagline);
    }

    public final String getName() {
        return this.name;
    }

    public final String getShort() {
        return this.short;
    }

    public final String getStandard() {
        return this.standard;
    }

    public final String getTagline() {
        return this.tagline;
    }

    public /* synthetic */ EditorialNotes(int i10, String str, String str2, String str3, String str4, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.name = null;
        } else {
            this.name = str;
        }
        if ((i10 & 2) == 0) {
            this.standard = null;
        } else {
            this.standard = str2;
        }
        if ((i10 & 4) == 0) {
            this.short = null;
        } else {
            this.short = str3;
        }
        if ((i10 & 8) == 0) {
            this.tagline = null;
        } else {
            this.tagline = str4;
        }
    }

    public EditorialNotes(String str, String str2, String str3, String str4) {
        this.name = str;
        this.standard = str2;
        this.short = str3;
        this.tagline = str4;
    }

    public /* synthetic */ EditorialNotes(String str, String str2, String str3, String str4, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }

    @InterfaceC18827v(names = {"long"})
    public static /* synthetic */ void getStandard$annotations() {
    }
}
