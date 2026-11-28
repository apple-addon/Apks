package com.apple.android.music.mediaapi.models.anthem;

import ek.b;
import fk.C4962e;
import fk.k0;
import fk.o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0017\u0018\u0000 &2\u00020\u0001:\u0002'&B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fBI\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/AnthemRequest;", "", "Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;", "initialize", "Lcom/apple/android/music/mediaapi/models/anthem/Form;", "form", "", "Lcom/apple/android/music/mediaapi/models/anthem/Revision;", "revisions", "", "meta", "<init>", "(Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;Lcom/apple/android/music/mediaapi/models/anthem/Form;Ljava/util/List;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;Lcom/apple/android/music/mediaapi/models/anthem/Form;Ljava/util/List;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/anthem/AnthemRequest;Lek/b;Ldk/e;)V", "Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;", "getInitialize", "()Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;", "Lcom/apple/android/music/mediaapi/models/anthem/Form;", "getForm", "()Lcom/apple/android/music/mediaapi/models/anthem/Form;", "Ljava/util/List;", "getRevisions", "()Ljava/util/List;", "Ljava/lang/String;", "getMeta", "()Ljava/lang/String;", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public class AnthemRequest {
    private final Form form;
    private final InitializeActionAnthem initialize;
    private final String meta;
    private final List<Revision> revisions;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final c<Object>[] $childSerializers = {null, null, new C4962e(Revision$$serializer.INSTANCE), null};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/AnthemRequest$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/AnthemRequest;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<AnthemRequest> serializer() {
            return AnthemRequest$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    public AnthemRequest() {
        this((InitializeActionAnthem) null, (Form) null, (List) null, (String) null, 15, (C5263g) null);
    }

    public static final /* synthetic */ void write$Self(AnthemRequest self, b output, e serialDesc) {
        c<Object>[] cVarArr = $childSerializers;
        if (output.u0(serialDesc) || self.initialize != null) {
            output.Z(serialDesc, 0, InitializeActionAnthem$$serializer.INSTANCE, self.initialize);
        }
        if (output.u0(serialDesc) || self.form != null) {
            output.Z(serialDesc, 1, Form$$serializer.INSTANCE, self.form);
        }
        if (output.u0(serialDesc) || self.revisions != null) {
            output.Z(serialDesc, 2, cVarArr[2], self.revisions);
        }
        if (!output.u0(serialDesc) && self.meta == null) {
            return;
        }
        output.Z(serialDesc, 3, o0.f58340a, self.meta);
    }

    public final Form getForm() {
        return this.form;
    }

    public final InitializeActionAnthem getInitialize() {
        return this.initialize;
    }

    public final String getMeta() {
        return this.meta;
    }

    public final List<Revision> getRevisions() {
        return this.revisions;
    }

    public /* synthetic */ AnthemRequest(int i10, InitializeActionAnthem initializeActionAnthem, Form form, List list, String str, k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.initialize = null;
        } else {
            this.initialize = initializeActionAnthem;
        }
        if ((i10 & 2) == 0) {
            this.form = null;
        } else {
            this.form = form;
        }
        if ((i10 & 4) == 0) {
            this.revisions = null;
        } else {
            this.revisions = list;
        }
        if ((i10 & 8) == 0) {
            this.meta = null;
        } else {
            this.meta = str;
        }
    }

    public AnthemRequest(InitializeActionAnthem initializeActionAnthem, Form form, List<Revision> list, String str) {
        this.initialize = initializeActionAnthem;
        this.form = form;
        this.revisions = list;
        this.meta = str;
    }

    public /* synthetic */ AnthemRequest(InitializeActionAnthem initializeActionAnthem, Form form, List list, String str, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? null : initializeActionAnthem, (i10 & 2) != 0 ? null : form, (i10 & 4) != 0 ? null : list, (i10 & 8) != 0 ? null : str);
    }
}
