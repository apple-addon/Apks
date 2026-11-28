package p924w4;

import java.util.List;
import p025B3.C0229a;
import p154H3.AbstractC1891g;

/* JADX INFO: renamed from: w4.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC24307m extends AbstractC1891g implements InterfaceC24302h {

    /* JADX INFO: renamed from: d */
    public InterfaceC24302h f82058d;

    /* JADX INFO: renamed from: e */
    public long f82059e;

    @Override // p154H3.AbstractC1891g
    /* JADX INFO: renamed from: g */
    public final void mo3184g() {
        super.mo3184g();
        this.f82058d = null;
    }

    @Override // p924w4.InterfaceC24302h
    public final List<C0229a> getCues(long j10) {
        InterfaceC24302h interfaceC24302h = this.f82058d;
        interfaceC24302h.getClass();
        return interfaceC24302h.getCues(j10 - this.f82059e);
    }

    @Override // p924w4.InterfaceC24302h
    public final long getEventTime(int i10) {
        InterfaceC24302h interfaceC24302h = this.f82058d;
        interfaceC24302h.getClass();
        return interfaceC24302h.getEventTime(i10) + this.f82059e;
    }

    @Override // p924w4.InterfaceC24302h
    public final int getEventTimeCount() {
        InterfaceC24302h interfaceC24302h = this.f82058d;
        interfaceC24302h.getClass();
        return interfaceC24302h.getEventTimeCount();
    }

    @Override // p924w4.InterfaceC24302h
    public final int getNextEventTimeIndex(long j10) {
        InterfaceC24302h interfaceC24302h = this.f82058d;
        interfaceC24302h.getClass();
        return interfaceC24302h.getNextEventTimeIndex(j10 - this.f82059e);
    }
}
