package p973ya;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.C15603v1;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: ya.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25354f implements InterfaceC10427i0<C15603v1, AbstractC10432l.a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25359k f87022a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f87023b;

    public C25354f(C25359k c25359k, MediaEntity mediaEntity) {
        this.f87022a = c25359k;
        this.f87023b = mediaEntity;
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
        if (i10 == 0) {
            this.f87022a.f87039a.m10231a(this.f87023b);
        }
    }
}
