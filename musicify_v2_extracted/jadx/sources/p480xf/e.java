package p480xf;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import p426uj.AbstractC6315g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends AbstractC6315g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f83843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextPaint f83844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC6315g f83845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f83846d;

    public e(d dVar, Context context, TextPaint textPaint, AbstractC6315g abstractC6315g) {
        this.f83846d = dVar;
        this.f83843a = context;
        this.f83844b = textPaint;
        this.f83845c = abstractC6315g;
    }

    @Override // p426uj.AbstractC6315g
    public final void a(int i10) {
        this.f83845c.a(i10);
    }

    @Override // p426uj.AbstractC6315g
    public final void b(Typeface typeface, boolean z10) {
        this.f83846d.g(this.f83843a, this.f83844b, typeface);
        this.f83845c.b(typeface, z10);
    }
}
