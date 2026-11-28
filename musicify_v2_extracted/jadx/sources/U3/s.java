package U3;

import java.util.List;
import p509z3.N;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class s implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f22042a;

    public s(q qVar) {
        this.f22042a = qVar;
    }

    @Override // U3.q
    public final boolean a(int i10, long j10) {
        return this.f22042a.a(i10, j10);
    }

    @Override // U3.q
    public final void b(long j10, long j11, long j12, List<? extends S3.d> list, S3.e[] eVarArr) {
        this.f22042a.b(j10, j11, j12, list, eVarArr);
    }

    @Override // U3.q
    public final boolean c(int i10, long j10) {
        return this.f22042a.c(i10, j10);
    }

    @Override // U3.q
    public final boolean d(long j10, S3.b bVar, List<? extends S3.d> list) {
        return this.f22042a.d(j10, bVar, list);
    }

    @Override // U3.q
    public final void disable() {
        this.f22042a.disable();
    }

    @Override // U3.q
    public final void e(boolean z10) {
        this.f22042a.e(z10);
    }

    @Override // U3.q
    public final void enable() {
        this.f22042a.enable();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s) {
            return this.f22042a.equals(((s) obj).f22042a);
        }
        return false;
    }

    @Override // U3.q
    public final int evaluateQueueSize(long j10, List<? extends S3.d> list) {
        return this.f22042a.evaluateQueueSize(j10, list);
    }

    @Override // U3.q
    public final void f() {
        this.f22042a.f();
    }

    @Override // U3.u
    public p509z3.r getFormat(int i10) {
        return this.f22042a.getFormat(i10);
    }

    @Override // U3.u
    public final int getIndexInTrackGroup(int i10) {
        return this.f22042a.getIndexInTrackGroup(i10);
    }

    @Override // U3.q
    public p509z3.r getSelectedFormat() {
        return this.f22042a.getSelectedFormat();
    }

    @Override // U3.q
    public final int getSelectedIndex() {
        return this.f22042a.getSelectedIndex();
    }

    @Override // U3.q
    public final int getSelectedIndexInTrackGroup() {
        return this.f22042a.getSelectedIndexInTrackGroup();
    }

    @Override // U3.q
    public final Object getSelectionData() {
        return this.f22042a.getSelectionData();
    }

    @Override // U3.q
    public final int getSelectionReason() {
        return this.f22042a.getSelectionReason();
    }

    @Override // U3.u
    public N getTrackGroup() {
        return this.f22042a.getTrackGroup();
    }

    public int hashCode() {
        return this.f22042a.hashCode();
    }

    @Override // U3.u
    public final int indexOf(int i10) {
        return this.f22042a.indexOf(i10);
    }

    @Override // U3.u
    public final int length() {
        return this.f22042a.length();
    }

    @Override // U3.q
    public final void onDiscontinuity() {
        this.f22042a.onDiscontinuity();
    }

    @Override // U3.q
    public final void onPlaybackSpeed(float f10) {
        this.f22042a.onPlaybackSpeed(f10);
    }
}
