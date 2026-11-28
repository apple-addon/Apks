package p956xf;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import p903uj.AbstractC23577g;

/* JADX INFO: renamed from: xf.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25118e extends AbstractC23577g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f85700a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TextPaint f85701b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC23577g f85702c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C25117d f85703d;

    public C25118e(C25117d c25117d, Context context, TextPaint textPaint, AbstractC23577g abstractC23577g) {
        this.f85703d = c25117d;
        this.f85700a = context;
        this.f85701b = textPaint;
        this.f85702c = abstractC23577g;
    }

    @Override // p903uj.AbstractC23577g
    /* JADX INFO: renamed from: a */
    public final void mo22322a(int i10) {
        this.f85702c.mo22322a(i10);
    }

    @Override // p903uj.AbstractC23577g
    /* JADX INFO: renamed from: b */
    public final void mo22323b(Typeface typeface, boolean z10) {
        this.f85703d.m31243g(this.f85700a, this.f85701b, typeface);
        this.f85702c.mo22323b(typeface, z10);
    }
}
