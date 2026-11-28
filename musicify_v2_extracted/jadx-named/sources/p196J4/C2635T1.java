package p196J4;

import android.os.RemoteException;
import android.view.View;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10421f0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.room.C14578h;
import p485X8.C7735m0;
import p828q7.AbstractC21860d;
import p828q7.C21861e;

/* JADX INFO: renamed from: J4.T1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2635T1 implements C2572G2.e, InterfaceC10427i0, InterfaceC10421f0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8368a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8369b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8370c;

    public /* synthetic */ C2635T1(Object obj, MediaEntity mediaEntity, int i10) {
        this.f8369b = obj;
        this.f8370c = mediaEntity;
        this.f8368a = i10;
    }

    @Override // com.airbnb.epoxy.InterfaceC10421f0
    /* JADX INFO: renamed from: a */
    public boolean mo4253a(AbstractC10469w abstractC10469w, Object obj, View view, int i10) {
        return PlaylistPageController.addTrackModel$lambda$91$lambda$85((PlaylistPageController) this.f8369b, (MediaEntity) this.f8370c, this.f8368a, (C21861e) abstractC10469w, (AbstractC21860d.a) obj, view, i10);
    }

    @Override // p196J4.C2572G2.e
    /* JADX INFO: renamed from: c */
    public void mo2433c(C2767q2.d dVar, int i10) throws RemoteException {
        dVar.mo4252i(i10, this.f8368a, (AbstractServiceC2541A1.a) this.f8370c, (String) this.f8369b);
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
        if (i10 == 0) {
            C14578h c14578h = ((C7735m0) this.f8369b).f26406g;
            EditorialElement editorialElement = (EditorialElement) this.f8370c;
            c14578h.getClass();
            C14578h.m18852a(editorialElement, this.f8368a);
        }
    }

    public /* synthetic */ C2635T1(String str, int i10, AbstractServiceC2541A1.a aVar) {
        this.f8369b = str;
        this.f8368a = i10;
        this.f8370c = aVar;
    }
}
