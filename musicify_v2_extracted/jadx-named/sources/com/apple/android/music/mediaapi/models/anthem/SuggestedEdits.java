package com.apple.android.music.mediaapi.models.anthem;

import dk.InterfaceC18177e;
import fk.C18545e;
import fk.C18558k0;
import fk.C18566o0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B5\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0002\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR6\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006$"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/SuggestedEdits;", "", "<init>", "()V", "", "seen0", "", "quickActions", "Ljava/util/ArrayList;", "Lcom/apple/android/music/mediaapi/models/anthem/Edits;", "edits", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/ArrayList;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/anthem/SuggestedEdits;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getQuickActions", "()Ljava/lang/String;", "setQuickActions", "(Ljava/lang/String;)V", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "getEdits", "()Ljava/util/ArrayList;", "setEdits", "(Ljava/util/ArrayList;)V", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class SuggestedEdits {
    private ArrayList<Edits> edits;
    private String quickActions;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, new C18545e(Edits$$serializer.INSTANCE)};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/SuggestedEdits$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/SuggestedEdits;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<SuggestedEdits> serializer() {
            return SuggestedEdits$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public SuggestedEdits() {
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(SuggestedEdits self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.quickActions != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.quickActions);
        }
        if (!output.mo24452u0(serialDesc) && self.edits == null) {
            return;
        }
        output.mo3434Z(serialDesc, 1, interfaceC10091cArr[1], self.edits);
    }

    public final ArrayList<Edits> getEdits() {
        return this.edits;
    }

    public final String getQuickActions() {
        return this.quickActions;
    }

    public final void setEdits(ArrayList<Edits> arrayList) {
        this.edits = arrayList;
    }

    public final void setQuickActions(String str) {
        this.quickActions = str;
    }

    public /* synthetic */ SuggestedEdits(int i10, String str, ArrayList arrayList, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.quickActions = null;
        } else {
            this.quickActions = str;
        }
        if ((i10 & 2) == 0) {
            this.edits = null;
        } else {
            this.edits = arrayList;
        }
    }
}
