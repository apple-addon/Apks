package p488y2;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f84794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f84795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f84796c;

    public a(int i10, j jVar, int i11) {
        this.f84794a = i10;
        this.f84795b = jVar;
        this.f84796c = i11;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f84794a);
        this.f84795b.f84798a.performAction(this.f84796c, bundle);
    }
}
