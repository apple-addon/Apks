package p956xf;

import android.graphics.Typeface;
import p903uj.AbstractC23577g;

/* JADX INFO: renamed from: xf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25114a extends AbstractC23577g {

    /* JADX INFO: renamed from: a */
    public final Typeface f85681a;

    /* JADX INFO: renamed from: b */
    public final a f85682b;

    /* JADX INFO: renamed from: c */
    public boolean f85683c;

    /* JADX INFO: renamed from: xf.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo29303a(Typeface typeface);
    }

    public C25114a(a aVar, Typeface typeface) {
        this.f85681a = typeface;
        this.f85682b = aVar;
    }

    @Override // p903uj.AbstractC23577g
    /* JADX INFO: renamed from: a */
    public final void mo22322a(int i10) {
        if (this.f85683c) {
            return;
        }
        this.f85682b.mo29303a(this.f85681a);
    }

    @Override // p903uj.AbstractC23577g
    /* JADX INFO: renamed from: b */
    public final void mo22323b(Typeface typeface, boolean z10) {
        if (this.f85683c) {
            return;
        }
        this.f85682b.mo29303a(typeface);
    }
}
