package p422U3;

import java.util.List;
import p381S3.AbstractC5728b;
import p381S3.AbstractC5730d;
import p381S3.InterfaceC5731e;
import p987z3.C25713N;
import p987z3.C25739r;

/* JADX INFO: renamed from: U3.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C6602s implements InterfaceC6600q {

    /* JADX INFO: renamed from: a */
    public final InterfaceC6600q f22325a;

    public C6602s(InterfaceC6600q interfaceC6600q) {
        this.f22325a = interfaceC6600q;
    }

    @Override // p422U3.InterfaceC6600q
    /* JADX INFO: renamed from: a */
    public final boolean mo8920a(int i10, long j10) {
        return this.f22325a.mo8920a(i10, j10);
    }

    @Override // p422U3.InterfaceC6600q
    /* JADX INFO: renamed from: b */
    public final void mo5345b(long j10, long j11, long j12, List<? extends AbstractC5730d> list, InterfaceC5731e[] interfaceC5731eArr) {
        this.f22325a.mo5345b(j10, j11, j12, list, interfaceC5731eArr);
    }

    @Override // p422U3.InterfaceC6600q
    /* JADX INFO: renamed from: c */
    public final boolean mo8921c(int i10, long j10) {
        return this.f22325a.mo8921c(i10, j10);
    }

    @Override // p422U3.InterfaceC6600q
    /* JADX INFO: renamed from: d */
    public final boolean mo8954d(long j10, AbstractC5728b abstractC5728b, List<? extends AbstractC5730d> list) {
        return this.f22325a.mo8954d(j10, abstractC5728b, list);
    }

    @Override // p422U3.InterfaceC6600q
    public final void disable() {
        this.f22325a.disable();
    }

    @Override // p422U3.InterfaceC6600q
    /* JADX INFO: renamed from: e */
    public final void mo8922e(boolean z10) {
        this.f22325a.mo8922e(z10);
    }

    @Override // p422U3.InterfaceC6600q
    public final void enable() {
        this.f22325a.enable();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6602s) {
            return this.f22325a.equals(((C6602s) obj).f22325a);
        }
        return false;
    }

    @Override // p422U3.InterfaceC6600q
    public final int evaluateQueueSize(long j10, List<? extends AbstractC5730d> list) {
        return this.f22325a.evaluateQueueSize(j10, list);
    }

    @Override // p422U3.InterfaceC6600q
    /* JADX INFO: renamed from: f */
    public final void mo8955f() {
        this.f22325a.mo8955f();
    }

    @Override // p422U3.InterfaceC6604u
    public C25739r getFormat(int i10) {
        return this.f22325a.getFormat(i10);
    }

    @Override // p422U3.InterfaceC6604u
    public final int getIndexInTrackGroup(int i10) {
        return this.f22325a.getIndexInTrackGroup(i10);
    }

    @Override // p422U3.InterfaceC6600q
    public C25739r getSelectedFormat() {
        return this.f22325a.getSelectedFormat();
    }

    @Override // p422U3.InterfaceC6600q
    public final int getSelectedIndex() {
        return this.f22325a.getSelectedIndex();
    }

    @Override // p422U3.InterfaceC6600q
    public final int getSelectedIndexInTrackGroup() {
        return this.f22325a.getSelectedIndexInTrackGroup();
    }

    @Override // p422U3.InterfaceC6600q
    public final Object getSelectionData() {
        return this.f22325a.getSelectionData();
    }

    @Override // p422U3.InterfaceC6600q
    public final int getSelectionReason() {
        return this.f22325a.getSelectionReason();
    }

    @Override // p422U3.InterfaceC6604u
    public C25713N getTrackGroup() {
        return this.f22325a.getTrackGroup();
    }

    public int hashCode() {
        return this.f22325a.hashCode();
    }

    @Override // p422U3.InterfaceC6604u
    public final int indexOf(int i10) {
        return this.f22325a.indexOf(i10);
    }

    @Override // p422U3.InterfaceC6604u
    public final int length() {
        return this.f22325a.length();
    }

    @Override // p422U3.InterfaceC6600q
    public final void onDiscontinuity() {
        this.f22325a.onDiscontinuity();
    }

    @Override // p422U3.InterfaceC6600q
    public final void onPlaybackSpeed(float f10) {
        this.f22325a.onPlaybackSpeed(f10);
    }
}
