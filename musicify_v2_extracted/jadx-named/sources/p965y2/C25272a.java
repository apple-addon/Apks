package p965y2;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: renamed from: y2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25272a extends ClickableSpan {

    /* JADX INFO: renamed from: a */
    public final int f86679a;

    /* JADX INFO: renamed from: b */
    public final C25281j f86680b;

    /* JADX INFO: renamed from: c */
    public final int f86681c;

    public C25272a(int i10, C25281j c25281j, int i11) {
        this.f86679a = i10;
        this.f86680b = c25281j;
        this.f86681c = i11;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f86679a);
        this.f86680b.f86683a.performAction(this.f86681c, bundle);
    }
}
