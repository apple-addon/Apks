package com.apple.android.music.model;

import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.typeadapter.SerializationUtils;
import ek.b;
import fk.k0;
import fk.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003BC\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0002\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u0012\u0004\b\u0018\u0010\u0003R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0019R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/model/MetricsBase;", "", "<init>", "()V", "", "seen0", Event.PAGE_DETAILS, "", Event.PAGE_TYPE, Event.PAGE, Event.PAGE_ID, "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/MetricsBase;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/Object;", "getPageDetails$annotations", "Ljava/lang/String;", "Companion", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class MetricsBase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public String page;
    public Object pageDetails;
    public String pageId;
    public String pageType;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/MetricsBase$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/MetricsBase;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<MetricsBase> serializer() {
            return MetricsBase$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    public MetricsBase() {
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(MetricsBase self, b output, e serialDesc) {
        if (output.u0(serialDesc) || self.pageDetails != null) {
            output.Z(serialDesc, 0, SerializationUtils.AnyValueSerializer.INSTANCE, self.pageDetails);
        }
        if (output.u0(serialDesc) || self.pageType != null) {
            output.Z(serialDesc, 1, o0.f58340a, self.pageType);
        }
        if (output.u0(serialDesc) || self.page != null) {
            output.Z(serialDesc, 2, o0.f58340a, self.page);
        }
        if (!output.u0(serialDesc) && self.pageId == null) {
            return;
        }
        output.Z(serialDesc, 3, o0.f58340a, self.pageId);
    }

    public /* synthetic */ MetricsBase(int i10, Object obj, String str, String str2, String str3, k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.pageDetails = null;
        } else {
            this.pageDetails = obj;
        }
        if ((i10 & 2) == 0) {
            this.pageType = null;
        } else {
            this.pageType = str;
        }
        if ((i10 & 4) == 0) {
            this.page = null;
        } else {
            this.page = str2;
        }
        if ((i10 & 8) == 0) {
            this.pageId = null;
        } else {
            this.pageId = str3;
        }
    }

    @h(with = SerializationUtils.AnyValueSerializer.class)
    public static /* synthetic */ void getPageDetails$annotations() {
    }
}
