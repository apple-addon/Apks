package p828q7;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p170I.C2084W;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: q7.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21867k {

    /* JADX INFO: renamed from: a */
    public final boolean f71218a;

    /* JADX INFO: renamed from: b */
    public final EnumC21868l f71219b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21237p<Integer, Boolean, Unit> f71220c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21233l<Integer, Unit> f71221d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC21233l<Integer, Boolean> f71222e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC21237p<Integer, Boolean, Unit> f71223f;

    /* JADX INFO: renamed from: g */
    public final int f71224g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC21233l<? super Integer, Unit> f71225h;

    /* JADX WARN: Multi-variable type inference failed */
    public C21867k(boolean z10, EnumC21868l selectAllMode, InterfaceC21237p<? super Integer, ? super Boolean, Unit> onSwipeToSelect, InterfaceC21233l<? super Integer, Unit> onDeleteTrackFromSession, InterfaceC21233l<? super Integer, Boolean> isTrackSelectedForDeletion, InterfaceC21237p<? super Integer, ? super Boolean, Unit> onPositionSelectedForDeletion, int i10, InterfaceC21233l<? super Integer, Unit> onHorizontalDraggedPosition) {
        C19981l.m26525g(selectAllMode, "selectAllMode");
        C19981l.m26525g(onSwipeToSelect, "onSwipeToSelect");
        C19981l.m26525g(onDeleteTrackFromSession, "onDeleteTrackFromSession");
        C19981l.m26525g(isTrackSelectedForDeletion, "isTrackSelectedForDeletion");
        C19981l.m26525g(onPositionSelectedForDeletion, "onPositionSelectedForDeletion");
        C19981l.m26525g(onHorizontalDraggedPosition, "onHorizontalDraggedPosition");
        this.f71218a = z10;
        this.f71219b = selectAllMode;
        this.f71220c = onSwipeToSelect;
        this.f71221d = onDeleteTrackFromSession;
        this.f71222e = isTrackSelectedForDeletion;
        this.f71223f = onPositionSelectedForDeletion;
        this.f71224g = i10;
        this.f71225h = onHorizontalDraggedPosition;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21867k)) {
            return false;
        }
        C21867k c21867k = (C21867k) obj;
        return this.f71218a == c21867k.f71218a && this.f71219b == c21867k.f71219b && C19981l.m26521c(this.f71220c, c21867k.f71220c) && C19981l.m26521c(this.f71221d, c21867k.f71221d) && C19981l.m26521c(this.f71222e, c21867k.f71222e) && C19981l.m26521c(this.f71223f, c21867k.f71223f) && this.f71224g == c21867k.f71224g && C19981l.m26521c(this.f71225h, c21867k.f71225h);
    }

    public final int hashCode() {
        return this.f71225h.hashCode() + C2084W.m3470a(this.f71224g, (this.f71223f.hashCode() + ((this.f71222e.hashCode() + ((this.f71221d.hashCode() + ((this.f71220c.hashCode() + ((this.f71219b.hashCode() + (Boolean.hashCode(this.f71218a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "PlaylistEditMultiSelectActions(isSelectModeOn=" + this.f71218a + ", selectAllMode=" + this.f71219b + ", onSwipeToSelect=" + this.f71220c + ", onDeleteTrackFromSession=" + this.f71221d + ", isTrackSelectedForDeletion=" + this.f71222e + ", onPositionSelectedForDeletion=" + this.f71223f + ", dragActionVisibleForPosition=" + this.f71224g + ", onHorizontalDraggedPosition=" + this.f71225h + ")";
    }
}
