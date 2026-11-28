package p330q;

import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.c;
import p310p.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f68801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f68802b;

    public a0(c cVar) {
        this.f68802b = cVar;
        Context context = cVar.f29828a.getContext();
        CharSequence charSequence = cVar.f29835h;
        a aVar = new a();
        aVar.f67462e = 4096;
        aVar.f67464g = 4096;
        aVar.l = null;
        aVar.f67469m = null;
        aVar.f67470n = false;
        aVar.f67471o = false;
        aVar.f67472p = 16;
        aVar.f67466i = context;
        aVar.f67458a = charSequence;
        this.f68801a = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        c cVar = this.f68802b;
        Window.Callback callback = cVar.f29838k;
        if (callback == null || !cVar.l) {
            return;
        }
        callback.onMenuItemSelected(0, this.f68801a);
    }
}
