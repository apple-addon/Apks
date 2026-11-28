package J4;

import android.os.RemoteException;
import android.view.View;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T1 implements G2.e, com.airbnb.epoxy.i0, com.airbnb.epoxy.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8277c;

    public /* synthetic */ T1(Object obj, MediaEntity mediaEntity, int i10) {
        this.f8276b = obj;
        this.f8277c = mediaEntity;
        this.f8275a = i10;
    }

    @Override // com.airbnb.epoxy.f0
    public boolean a(AbstractC3245w abstractC3245w, Object obj, View view, int i10) {
        return PlaylistPageController.addTrackModel$lambda$91$lambda$85((PlaylistPageController) this.f8276b, (MediaEntity) this.f8277c, this.f8275a, (p337q7.e) abstractC3245w, (q7.d.a) obj, view, i10);
    }

    @Override // J4.G2.e
    public void c(C1452q2.d dVar, int i10) throws RemoteException {
        dVar.i(i10, this.f8275a, (A1.a) this.f8277c, (String) this.f8276b);
    }

    @Override // com.airbnb.epoxy.i0
    public void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
        if (i10 == 0) {
            com.apple.android.music.room.h hVar = ((X8.m0) this.f8276b).f26057g;
            EditorialElement editorialElement = (EditorialElement) this.f8277c;
            hVar.getClass();
            com.apple.android.music.room.h.a(editorialElement, this.f8275a);
        }
    }

    public /* synthetic */ T1(String str, int i10, A1.a aVar) {
        this.f8276b = str;
        this.f8275a = i10;
        this.f8277c = aVar;
    }
}
