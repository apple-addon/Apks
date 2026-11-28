package p182Ib;

import com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Ib.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.radio.RadioGetTracksRequestKt", m24904f = "RadioGetTracksRequest.kt", m24905l = {74}, m24906m = "getRadioTracks")
public final class C2353c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public RadioGetTracksResponse.Companion f7660a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f7661b;

    /* JADX INFO: renamed from: c */
    public int f7662c;

    public C2353c() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f7661b = obj;
        this.f7662c |= Integer.MIN_VALUE;
        return C2354d.m3728a(null, null, false, 0, false, false, false, null, this);
    }
}
