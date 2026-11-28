package p480xf;

import android.graphics.Typeface;
import p426uj.AbstractC6315g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends AbstractC6315g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Typeface f83825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0889a f83826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f83827c;

    /* JADX INFO: renamed from: xf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0889a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0889a interfaceC0889a, Typeface typeface) {
        this.f83825a = typeface;
        this.f83826b = interfaceC0889a;
    }

    @Override // p426uj.AbstractC6315g
    public final void a(int i10) {
        if (this.f83827c) {
            return;
        }
        this.f83826b.a(this.f83825a);
    }

    @Override // p426uj.AbstractC6315g
    public final void b(Typeface typeface, boolean z10) {
        if (this.f83827c) {
            return;
        }
        this.f83826b.a(typeface);
    }
}
