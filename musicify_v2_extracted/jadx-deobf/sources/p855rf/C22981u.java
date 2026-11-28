package p855rf;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;
import p903uj.AbstractC23577g;
import p956xf.C25117d;

/* JADX INFO: renamed from: rf.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22981u {

    /* JADX INFO: renamed from: c */
    public float f76847c;

    /* JADX INFO: renamed from: d */
    public float f76848d;

    /* JADX INFO: renamed from: f */
    public final WeakReference<b> f76850f;

    /* JADX INFO: renamed from: g */
    public C25117d f76851g;

    /* JADX INFO: renamed from: a */
    public final TextPaint f76845a = new TextPaint(1);

    /* JADX INFO: renamed from: b */
    public final a f76846b = new a();

    /* JADX INFO: renamed from: e */
    public boolean f76849e = true;

    /* JADX INFO: renamed from: rf.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC23577g {
        public a() {
        }

        @Override // p903uj.AbstractC23577g
        /* JADX INFO: renamed from: a */
        public final void mo22322a(int i10) {
            C22981u c22981u = C22981u.this;
            c22981u.f76849e = true;
            b bVar = c22981u.f76850f.get();
            if (bVar != null) {
                bVar.mo10812a();
            }
        }

        @Override // p903uj.AbstractC23577g
        /* JADX INFO: renamed from: b */
        public final void mo22323b(Typeface typeface, boolean z10) {
            if (z10) {
                return;
            }
            C22981u c22981u = C22981u.this;
            c22981u.f76849e = true;
            b bVar = c22981u.f76850f.get();
            if (bVar != null) {
                bVar.mo10812a();
            }
        }
    }

    /* JADX INFO: renamed from: rf.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo10812a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public C22981u(b bVar) {
        this.f76850f = new WeakReference<>(null);
        this.f76850f = new WeakReference<>(bVar);
    }

    /* JADX INFO: renamed from: a */
    public final void m29313a(String str) {
        TextPaint textPaint = this.f76845a;
        this.f76847c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        this.f76848d = str != null ? Math.abs(textPaint.getFontMetrics().ascent) : 0.0f;
        this.f76849e = false;
    }

    /* JADX INFO: renamed from: b */
    public final void m29314b(C25117d c25117d, Context context) {
        if (this.f76851g != c25117d) {
            this.f76851g = c25117d;
            if (c25117d != null) {
                TextPaint textPaint = this.f76845a;
                a aVar = this.f76846b;
                c25117d.m31242f(context, textPaint, aVar);
                b bVar = this.f76850f.get();
                if (bVar != null) {
                    textPaint.drawableState = bVar.getState();
                }
                c25117d.m31241e(context, textPaint, aVar);
                this.f76849e = true;
            }
            b bVar2 = this.f76850f.get();
            if (bVar2 != null) {
                bVar2.mo10812a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }
}
