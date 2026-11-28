package p359R2;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Trace;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.emoji2.text.C8975c;
import androidx.emoji2.text.C8977e;
import java.nio.MappedByteBuffer;
import p771n2.C20731e;
import p771n2.C20734h;
import p875t2.C23260m;

/* JADX INFO: renamed from: R2.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4950j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16662a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f16663b;

    public /* synthetic */ RunnableC4950j(Object obj, int i10) {
        this.f16662a = i10;
        this.f16663b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16662a) {
            case 0:
                C8977e.b bVar = (C8977e.b) this.f16663b;
                synchronized (bVar.f31300d) {
                    try {
                        if (bVar.f31304h == null) {
                            return;
                        }
                        try {
                            C23260m c23260mM12131c = bVar.m12131c();
                            int i10 = c23260mM12131c.f77599e;
                            if (i10 == 2) {
                                synchronized (bVar.f31300d) {
                                }
                            }
                            if (i10 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i10 + ")");
                            }
                            try {
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                C8977e.a aVar = bVar.f31299c;
                                Context context = bVar.f31297a;
                                aVar.getClass();
                                Typeface typefaceM27302a = C20731e.m27302a(context, new C23260m[]{c23260mM12131c}, 0);
                                MappedByteBuffer mappedByteBufferM27310a = C20734h.m27310a(bVar.f31297a, c23260mM12131c.f77595a);
                                if (mappedByteBufferM27310a == null || typefaceM27302a == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    C4952l c4952l = new C4952l(typefaceM27302a, C4951k.m7188a(mappedByteBufferM27310a));
                                    Trace.endSection();
                                    Trace.endSection();
                                    synchronized (bVar.f31300d) {
                                        try {
                                            C8975c.h hVar = bVar.f31304h;
                                            if (hVar != null) {
                                                hVar.mo12120b(c4952l);
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                        break;
                                    }
                                    bVar.m12130b();
                                    return;
                                } catch (Throwable th3) {
                                    Trace.endSection();
                                    throw th3;
                                }
                            } catch (Throwable th4) {
                                Trace.endSection();
                                throw th4;
                            }
                            break;
                        } catch (Throwable th5) {
                            synchronized (bVar.f31300d) {
                                try {
                                    C8975c.h hVar2 = bVar.f31304h;
                                    if (hVar2 != null) {
                                        hVar2.mo12119a(th5);
                                    }
                                    bVar.m12130b();
                                    return;
                                } catch (Throwable th6) {
                                    throw th6;
                                }
                            }
                        }
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
            default:
                View view = (View) this.f16663b;
                ((InputMethodManager) view.getContext().getSystemService(InputMethodManager.class)).showSoftInput(view, 1);
                return;
        }
    }
}
