package p365rf;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;
import p426uj.AbstractC6315g;
import p480xf.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f75121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f75122d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final WeakReference<b> f75124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d f75125g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f75119a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f75120b = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f75123e = true;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC6315g {
        public a() {
        }

        @Override // p426uj.AbstractC6315g
        public final void a(int i10) {
            u uVar = u.this;
            uVar.f75123e = true;
            b bVar = uVar.f75124f.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // p426uj.AbstractC6315g
        public final void b(Typeface typeface, boolean z10) {
            if (z10) {
                return;
            }
            u uVar = u.this;
            uVar.f75123e = true;
            b bVar = uVar.f75124f.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public u(b bVar) {
        this.f75124f = new WeakReference<>(null);
        this.f75124f = new WeakReference<>(bVar);
    }

    public final void a(String str) {
        TextPaint textPaint = this.f75119a;
        this.f75121c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        this.f75122d = str != null ? Math.abs(textPaint.getFontMetrics().ascent) : 0.0f;
        this.f75123e = false;
    }

    public final void b(d dVar, Context context) {
        if (this.f75125g != dVar) {
            this.f75125g = dVar;
            if (dVar != null) {
                TextPaint textPaint = this.f75119a;
                a aVar = this.f75120b;
                dVar.f(context, textPaint, aVar);
                b bVar = this.f75124f.get();
                if (bVar != null) {
                    textPaint.drawableState = bVar.getState();
                }
                dVar.e(context, textPaint, aVar);
                this.f75123e = true;
            }
            b bVar2 = this.f75124f.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }
}
