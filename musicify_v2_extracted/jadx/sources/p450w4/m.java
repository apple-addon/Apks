package p450w4;

import B3.a;
import H3.g;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class m extends g implements h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f80231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f80232e;

    @Override // H3.g
    public final void g() {
        super.g();
        this.f80231d = null;
    }

    @Override // p450w4.h
    public final List<a> getCues(long j10) {
        h hVar = this.f80231d;
        hVar.getClass();
        return hVar.getCues(j10 - this.f80232e);
    }

    @Override // p450w4.h
    public final long getEventTime(int i10) {
        h hVar = this.f80231d;
        hVar.getClass();
        return hVar.getEventTime(i10) + this.f80232e;
    }

    @Override // p450w4.h
    public final int getEventTimeCount() {
        h hVar = this.f80231d;
        hVar.getClass();
        return hVar.getEventTimeCount();
    }

    @Override // p450w4.h
    public final int getNextEventTimeIndex(long j10) {
        h hVar = this.f80231d;
        hVar.getClass();
        return hVar.getNextEventTimeIndex(j10 - this.f80232e);
    }
}
