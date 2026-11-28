package p973ya;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.C10592S0;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: ya.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25363o implements InterfaceC10427i0<C10592S0, AbstractC10432l.a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25368t f87060a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f87061b;

    public C25363o(C25368t c25368t, MediaEntity mediaEntity) {
        this.f87060a = c25368t;
        this.f87061b = mediaEntity;
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
        if (i10 == 0) {
            this.f87060a.f87039a.m10231a(this.f87061b);
        }
    }
}
