package R2;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Trace;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.nio.MappedByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16462b;

    public /* synthetic */ j(Object obj, int i10) {
        this.f16461a = i10;
        this.f16462b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16461a) {
            case 0:
                androidx.emoji2.text.e.b bVar = (androidx.emoji2.text.e.b) this.f16462b;
                synchronized (bVar.f30843d) {
                    try {
                        if (bVar.f30847h == null) {
                            return;
                        }
                        try {
                            p392t2.m mVarC = bVar.c();
                            int i10 = mVarC.f75862e;
                            if (i10 == 2) {
                                synchronized (bVar.f30843d) {
                                }
                            }
                            if (i10 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i10 + ")");
                            }
                            try {
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                androidx.emoji2.text.e.a aVar = bVar.f30842c;
                                Context context = bVar.f30840a;
                                aVar.getClass();
                                Typeface typefaceA = p272n2.e.a(context, new p392t2.m[]{mVarC}, 0);
                                MappedByteBuffer mappedByteBufferA = p272n2.h.a(bVar.f30840a, mVarC.f75858a);
                                if (mappedByteBufferA == null || typefaceA == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    l lVar = new l(typefaceA, k.a(mappedByteBufferA));
                                    Trace.endSection();
                                    Trace.endSection();
                                    synchronized (bVar.f30843d) {
                                        try {
                                            androidx.emoji2.text.c.h hVar = bVar.f30847h;
                                            if (hVar != null) {
                                                hVar.b(lVar);
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                        break;
                                    }
                                    bVar.b();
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
                            synchronized (bVar.f30843d) {
                                try {
                                    androidx.emoji2.text.c.h hVar2 = bVar.f30847h;
                                    if (hVar2 != null) {
                                        hVar2.a(th5);
                                    }
                                    bVar.b();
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
                View view = (View) this.f16462b;
                ((InputMethodManager) view.getContext().getSystemService(InputMethodManager.class)).showSoftInput(view, 1);
                return;
        }
    }
}
