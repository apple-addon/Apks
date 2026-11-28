package p337q7;

import I.W;
import kotlin.Unit;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f69510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f69511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p<Integer, Boolean, Unit> f69512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l<Integer, Unit> f69513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l<Integer, Boolean> f69514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p<Integer, Boolean, Unit> f69515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f69516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l<? super Integer, Unit> f69517h;

    /* JADX WARN: Multi-variable type inference failed */
    public k(boolean z10, l selectAllMode, p<? super Integer, ? super Boolean, Unit> onSwipeToSelect, l<? super Integer, Unit> onDeleteTrackFromSession, l<? super Integer, Boolean> isTrackSelectedForDeletion, p<? super Integer, ? super Boolean, Unit> onPositionSelectedForDeletion, int i10, l<? super Integer, Unit> onHorizontalDraggedPosition) {
        kotlin.jvm.internal.l.g(selectAllMode, "selectAllMode");
        kotlin.jvm.internal.l.g(onSwipeToSelect, "onSwipeToSelect");
        kotlin.jvm.internal.l.g(onDeleteTrackFromSession, "onDeleteTrackFromSession");
        kotlin.jvm.internal.l.g(isTrackSelectedForDeletion, "isTrackSelectedForDeletion");
        kotlin.jvm.internal.l.g(onPositionSelectedForDeletion, "onPositionSelectedForDeletion");
        kotlin.jvm.internal.l.g(onHorizontalDraggedPosition, "onHorizontalDraggedPosition");
        this.f69510a = z10;
        this.f69511b = selectAllMode;
        this.f69512c = onSwipeToSelect;
        this.f69513d = onDeleteTrackFromSession;
        this.f69514e = isTrackSelectedForDeletion;
        this.f69515f = onPositionSelectedForDeletion;
        this.f69516g = i10;
        this.f69517h = onHorizontalDraggedPosition;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f69510a == kVar.f69510a && this.f69511b == kVar.f69511b && kotlin.jvm.internal.l.c(this.f69512c, kVar.f69512c) && kotlin.jvm.internal.l.c(this.f69513d, kVar.f69513d) && kotlin.jvm.internal.l.c(this.f69514e, kVar.f69514e) && kotlin.jvm.internal.l.c(this.f69515f, kVar.f69515f) && this.f69516g == kVar.f69516g && kotlin.jvm.internal.l.c(this.f69517h, kVar.f69517h);
    }

    public final int hashCode() {
        return this.f69517h.hashCode() + W.a(this.f69516g, (this.f69515f.hashCode() + ((this.f69514e.hashCode() + ((this.f69513d.hashCode() + ((this.f69512c.hashCode() + ((this.f69511b.hashCode() + (Boolean.hashCode(this.f69510a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "PlaylistEditMultiSelectActions(isSelectModeOn=" + this.f69510a + ", selectAllMode=" + this.f69511b + ", onSwipeToSelect=" + this.f69512c + ", onDeleteTrackFromSession=" + this.f69513d + ", isTrackSelectedForDeletion=" + this.f69514e + ", onPositionSelectedForDeletion=" + this.f69515f + ", dragActionVisibleForPosition=" + this.f69516g + ", onHorizontalDraggedPosition=" + this.f69517h + ")";
    }
}
