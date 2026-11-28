package p671ha;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: renamed from: ha.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18892b extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Float f60671a;

    public C18892b(Float f10) {
        this.f60671a = f10;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f60671a.floatValue());
    }
}
