package androidx.emoji2.text;

import F.C1094b;
import R2.i;
import R2.l;
import R2.m;
import R2.p;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f30818j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile c f30819k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f30820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1094b f30821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f30822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f30823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f30824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f30825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f30826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f30827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final R2.c f30828i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile R2.h f30829b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile l f30830c;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f30831a;

        public b(c cVar) {
            this.f30831a = cVar;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0355c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g f30832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f30833b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final R2.c f30834c = new R2.c();

        public AbstractC0355c(g gVar) {
            this.f30832a = gVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f30835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f30836b;

        public f(List list, int i10, Throwable th2) {
            p133g1.c.f(list, "initCallbacks cannot be null");
            this.f30835a = new ArrayList(list);
            this.f30836b = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f30835a;
            int size = arrayList.size();
            int i10 = 0;
            if (this.f30836b != 1) {
                while (i10 < size) {
                    ((e) arrayList.get(i10)).a();
                    i10++;
                }
            } else {
                while (i10 < size) {
                    ((e) arrayList.get(i10)).b();
                    i10++;
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface g {
        void a(h hVar);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class h {
        public abstract void a(Throwable th2);

        public abstract void b(l lVar);
    }

    public c(EmojiCompatInitializer.a aVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f30820a = reentrantReadWriteLock;
        this.f30822c = 3;
        g gVar = aVar.f30832a;
        this.f30825f = gVar;
        int i10 = aVar.f30833b;
        this.f30827h = i10;
        this.f30828i = aVar.f30834c;
        this.f30823d = new Handler(Looper.getMainLooper());
        this.f30821b = new C1094b(null);
        this.f30826g = new d();
        a aVar2 = new a(this);
        this.f30824e = aVar2;
        reentrantReadWriteLock.writeLock().lock();
        if (i10 == 0) {
            try {
                this.f30822c = 0;
            } catch (Throwable th2) {
                this.f30820a.writeLock().unlock();
                throw th2;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (c() == 0) {
            try {
                gVar.a(new androidx.emoji2.text.b(aVar2));
            } catch (Throwable th3) {
                f(th3);
            }
        }
    }

    public static c a() {
        c cVar;
        synchronized (f30818j) {
            cVar = f30819k;
            p133g1.c.g("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.", cVar != null);
        }
        return cVar;
    }

    public static boolean d() {
        return f30819k != null;
    }

    public final int b(int i10, CharSequence charSequence) {
        p133g1.c.g("Not initialized yet", c() == 1);
        p133g1.c.f(charSequence, "charSequence cannot be null");
        R2.h hVar = this.f30824e.f30829b;
        hVar.getClass();
        if (i10 < 0 || i10 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            i[] iVarArr = (i[]) spanned.getSpans(i10, i10 + 1, i.class);
            if (iVarArr.length > 0) {
                return spanned.getSpanStart(iVarArr[0]);
            }
        }
        return ((R2.h.c) hVar.c(charSequence, Math.max(0, i10 - 16), Math.min(charSequence.length(), i10 + 16), Log.LOG_LEVEL_OFF, true, new R2.h.c(i10))).f16448b;
    }

    public final int c() {
        this.f30820a.readLock().lock();
        try {
            return this.f30822c;
        } finally {
            this.f30820a.readLock().unlock();
        }
    }

    public final void e() {
        p133g1.c.g("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading", this.f30827h == 1);
        if (c() == 1) {
            return;
        }
        this.f30820a.writeLock().lock();
        try {
            if (this.f30822c == 0) {
                this.f30820a.writeLock().unlock();
                return;
            }
            this.f30822c = 0;
            this.f30820a.writeLock().unlock();
            a aVar = this.f30824e;
            c cVar = aVar.f30831a;
            try {
                cVar.f30825f.a(new androidx.emoji2.text.b(aVar));
            } catch (Throwable th2) {
                cVar.f(th2);
            }
        } catch (Throwable th3) {
            this.f30820a.writeLock().unlock();
            throw th3;
        }
    }

    public final void f(Throwable th2) {
        ArrayList arrayList = new ArrayList();
        this.f30820a.writeLock().lock();
        try {
            this.f30822c = 2;
            arrayList.addAll(this.f30821b);
            this.f30821b.clear();
            this.f30820a.writeLock().unlock();
            this.f30823d.post(new f(arrayList, this.f30822c, th2));
        } catch (Throwable th3) {
            this.f30820a.writeLock().unlock();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00a8 A[Catch: all -> 0x008b, TryCatch #1 {all -> 0x008b, blocks: (B:35:0x0063, B:38:0x0068, B:40:0x006c, B:42:0x0079, B:49:0x0098, B:51:0x00a2, B:53:0x00a5, B:55:0x00a8, B:57:0x00b8, B:58:0x00bb), top: B:92:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00b8 A[Catch: all -> 0x008b, TryCatch #1 {all -> 0x008b, blocks: (B:35:0x0063, B:38:0x0068, B:40:0x006c, B:42:0x0079, B:49:0x0098, B:51:0x00a2, B:53:0x00a5, B:55:0x00a8, B:57:0x00b8, B:58:0x00bb), top: B:92:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:83:0x0104  */
    /* JADX WARN: Code duplicated, block: B:97:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    public final CharSequence g(int i10, int i11, int i12, CharSequence charSequence) {
        Throwable th2;
        CharSequence charSequence2;
        int i13;
        int i14;
        i[] iVarArr;
        int spanStart;
        p133g1.c.g("Not initialized yet", c() == 1);
        if (i10 < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        p133g1.c.d("start should be <= than end", i10 <= i11);
        p pVar = null;
        if (charSequence == null) {
            return null;
        }
        p133g1.c.d("start should be < than charSequence length", i10 <= charSequence.length());
        p133g1.c.d("end should be < than charSequence length", i11 <= charSequence.length());
        if (charSequence.length() == 0 || i10 == i11) {
            return charSequence;
        }
        boolean z10 = i12 == 1;
        R2.h hVar = this.f30824e.f30829b;
        hVar.getClass();
        boolean z11 = charSequence instanceof m;
        if (z11) {
            ((m) charSequence).a();
        }
        if (z11) {
            pVar = new p((Spannable) charSequence);
            if (pVar != null) {
                for (i iVar : iVarArr) {
                    spanStart = pVar.f16479b.getSpanStart(iVar);
                    int spanEnd = pVar.f16479b.getSpanEnd(iVar);
                    if (spanStart != i11) {
                        pVar.removeSpan(iVar);
                    }
                    i10 = Math.min(spanStart, i10);
                    i11 = Math.max(spanEnd, i11);
                }
            }
            i13 = i10;
            i14 = i11;
            if (i13 != i14) {
                charSequence2 = charSequence;
                if (!z11) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                if (!z11) {
                    return charSequence2;
                }
            }
            ((m) charSequence2).b();
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    pVar = new p((Spannable) charSequence);
                } catch (Throwable th3) {
                    th = th3;
                    charSequence2 = charSequence;
                    th2 = th;
                    if (!z11) {
                        throw th2;
                    }
                    ((m) charSequence2).b();
                    throw th2;
                }
            } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i10 - 1, i11 + 1, i.class) <= i11) {
                pVar = new p();
                pVar.f16478a = false;
                pVar.f16479b = new SpannableString(charSequence);
            }
            if (pVar != null && (iVarArr = (i[]) pVar.f16479b.getSpans(i10, i11, i.class)) != null && iVarArr.length > 0) {
                while (i < r2) {
                    spanStart = pVar.f16479b.getSpanStart(iVar);
                    int spanEnd2 = pVar.f16479b.getSpanEnd(iVar);
                    if (spanStart != i11) {
                        pVar.removeSpan(iVar);
                    }
                    i10 = Math.min(spanStart, i10);
                    i11 = Math.max(spanEnd2, i11);
                }
            }
            i13 = i10;
            i14 = i11;
            if (i13 != i14 || i13 >= charSequence.length()) {
                charSequence2 = charSequence;
                if (!z11) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                try {
                    p pVar2 = (p) hVar.c(charSequence2, i13, i14, Log.LOG_LEVEL_OFF, z10, new R2.h.a(pVar, hVar.f16442a));
                    if (pVar2 != null) {
                        Spannable spannable = pVar2.f16479b;
                        if (z11) {
                            ((m) charSequence2).b();
                        }
                        return spannable;
                    }
                    if (!z11) {
                        return charSequence2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    if (!z11) {
                        throw th2;
                    }
                    ((m) charSequence2).b();
                    throw th2;
                }
            }
            ((m) charSequence2).b();
            return charSequence2;
        } catch (Throwable th5) {
            th2 = th5;
            charSequence2 = charSequence;
        }
        if (!z11) {
            throw th2;
        }
        ((m) charSequence2).b();
        throw th2;
    }

    public final void h(e eVar) {
        p133g1.c.f(eVar, "initCallback cannot be null");
        this.f30820a.writeLock().lock();
        try {
            if (this.f30822c == 1 || this.f30822c == 2) {
                this.f30823d.post(new f(Arrays.asList(eVar), this.f30822c, null));
            } else {
                this.f30821b.add(eVar);
            }
        } finally {
            this.f30820a.writeLock().unlock();
        }
    }

    public final void i(EditorInfo editorInfo) {
        if (c() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        a aVar = this.f30824e;
        aVar.getClass();
        Bundle bundle = editorInfo.extras;
        S2.b bVar = aVar.f30830c.f16463a;
        int iA = bVar.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? bVar.f19099b.getInt(iA + bVar.f19098a) : 0);
        Bundle bundle2 = editorInfo.extras;
        aVar.f30831a.getClass();
        bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {
        public void a() {
        }

        public void b() {
        }
    }
}
