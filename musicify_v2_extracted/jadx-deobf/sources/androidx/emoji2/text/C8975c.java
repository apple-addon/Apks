package androidx.emoji2.text;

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
import p108F.C1201b;
import p359R2.AbstractC4949i;
import p359R2.C4943c;
import p359R2.C4948h;
import p359R2.C4952l;
import p359R2.C4953m;
import p359R2.C4956p;
import p380S2.C5725b;
import p649g1.C18623c;

/* JADX INFO: renamed from: androidx.emoji2.text.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8975c {

    /* JADX INFO: renamed from: j */
    public static final Object f31275j = new Object();

    /* JADX INFO: renamed from: k */
    public static volatile C8975c f31276k;

    /* JADX INFO: renamed from: a */
    public final ReentrantReadWriteLock f31277a;

    /* JADX INFO: renamed from: b */
    public final C1201b f31278b;

    /* JADX INFO: renamed from: c */
    public volatile int f31279c;

    /* JADX INFO: renamed from: d */
    public final Handler f31280d;

    /* JADX INFO: renamed from: e */
    public final a f31281e;

    /* JADX INFO: renamed from: f */
    public final g f31282f;

    /* JADX INFO: renamed from: g */
    public final d f31283g;

    /* JADX INFO: renamed from: h */
    public final int f31284h;

    /* JADX INFO: renamed from: i */
    public final C4943c f31285i;

    /* JADX INFO: renamed from: androidx.emoji2.text.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends b {

        /* JADX INFO: renamed from: b */
        public volatile C4948h f31286b;

        /* JADX INFO: renamed from: c */
        public volatile C4952l f31287c;
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final C8975c f31288a;

        public b(C8975c c8975c) {
            this.f31288a = c8975c;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {

        /* JADX INFO: renamed from: a */
        public final g f31289a;

        /* JADX INFO: renamed from: b */
        public int f31290b = 0;

        /* JADX INFO: renamed from: c */
        public final C4943c f31291c = new C4943c();

        public c(g gVar) {
            this.f31289a = gVar;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f implements Runnable {

        /* JADX INFO: renamed from: a */
        public final ArrayList f31292a;

        /* JADX INFO: renamed from: b */
        public final int f31293b;

        public f(List list, int i10, Throwable th2) {
            C18623c.m24751f(list, "initCallbacks cannot be null");
            this.f31292a = new ArrayList(list);
            this.f31293b = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f31292a;
            int size = arrayList.size();
            int i10 = 0;
            if (this.f31293b != 1) {
                while (i10 < size) {
                    ((e) arrayList.get(i10)).mo3118a();
                    i10++;
                }
            } else {
                while (i10 < size) {
                    ((e) arrayList.get(i10)).mo3119b();
                    i10++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$g */
    /* JADX INFO: compiled from: MusicApp */
    public interface g {
        /* JADX INFO: renamed from: a */
        void mo12117a(h hVar);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$h */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class h {
        /* JADX INFO: renamed from: a */
        public abstract void mo12119a(Throwable th2);

        /* JADX INFO: renamed from: b */
        public abstract void mo12120b(C4952l c4952l);
    }

    public C8975c(EmojiCompatInitializer.C8970a c8970a) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f31277a = reentrantReadWriteLock;
        this.f31279c = 3;
        g gVar = c8970a.f31289a;
        this.f31282f = gVar;
        int i10 = c8970a.f31290b;
        this.f31284h = i10;
        this.f31285i = c8970a.f31291c;
        this.f31280d = new Handler(Looper.getMainLooper());
        this.f31278b = new C1201b(null);
        this.f31283g = new d();
        a aVar = new a(this);
        this.f31281e = aVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i10 == 0) {
            try {
                this.f31279c = 0;
            } catch (Throwable th2) {
                this.f31277a.writeLock().unlock();
                throw th2;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (m12124c() == 0) {
            try {
                gVar.mo12117a(new C8974b(aVar));
            } catch (Throwable th3) {
                m12126f(th3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C8975c m12121a() {
        C8975c c8975c;
        synchronized (f31275j) {
            c8975c = f31276k;
            C18623c.m24752g("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.", c8975c != null);
        }
        return c8975c;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m12122d() {
        return f31276k != null;
    }

    /* JADX INFO: renamed from: b */
    public final int m12123b(int i10, CharSequence charSequence) {
        C18623c.m24752g("Not initialized yet", m12124c() == 1);
        C18623c.m24751f(charSequence, "charSequence cannot be null");
        C4948h c4948h = this.f31281e.f31286b;
        c4948h.getClass();
        if (i10 < 0 || i10 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            AbstractC4949i[] abstractC4949iArr = (AbstractC4949i[]) spanned.getSpans(i10, i10 + 1, AbstractC4949i.class);
            if (abstractC4949iArr.length > 0) {
                return spanned.getSpanStart(abstractC4949iArr[0]);
            }
        }
        return ((C4948h.c) c4948h.m7184c(charSequence, Math.max(0, i10 - 16), Math.min(charSequence.length(), i10 + 16), Log.LOG_LEVEL_OFF, true, new C4948h.c(i10))).f16649b;
    }

    /* JADX INFO: renamed from: c */
    public final int m12124c() {
        this.f31277a.readLock().lock();
        try {
            return this.f31279c;
        } finally {
            this.f31277a.readLock().unlock();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m12125e() {
        C18623c.m24752g("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading", this.f31284h == 1);
        if (m12124c() == 1) {
            return;
        }
        this.f31277a.writeLock().lock();
        try {
            if (this.f31279c == 0) {
                this.f31277a.writeLock().unlock();
                return;
            }
            this.f31279c = 0;
            this.f31277a.writeLock().unlock();
            a aVar = this.f31281e;
            C8975c c8975c = aVar.f31288a;
            try {
                c8975c.f31282f.mo12117a(new C8974b(aVar));
            } catch (Throwable th2) {
                c8975c.m12126f(th2);
            }
        } catch (Throwable th3) {
            this.f31277a.writeLock().unlock();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m12126f(Throwable th2) {
        ArrayList arrayList = new ArrayList();
        this.f31277a.writeLock().lock();
        try {
            this.f31279c = 2;
            arrayList.addAll(this.f31278b);
            this.f31278b.clear();
            this.f31277a.writeLock().unlock();
            this.f31280d.post(new f(arrayList, this.f31279c, th2));
        } catch (Throwable th3) {
            this.f31277a.writeLock().unlock();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00a8 A[Catch: all -> 0x008b, TryCatch #1 {all -> 0x008b, blocks: (B:35:0x0063, B:38:0x0068, B:40:0x006c, B:42:0x0079, B:49:0x0098, B:51:0x00a2, B:53:0x00a5, B:55:0x00a8, B:57:0x00b8, B:58:0x00bb), top: B:92:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00b8 A[Catch: all -> 0x008b, TryCatch #1 {all -> 0x008b, blocks: (B:35:0x0063, B:38:0x0068, B:40:0x006c, B:42:0x0079, B:49:0x0098, B:51:0x00a2, B:53:0x00a5, B:55:0x00a8, B:57:0x00b8, B:58:0x00bb), top: B:92:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:83:0x0104  */
    /* JADX WARN: Code duplicated, block: B:97:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public final CharSequence m12127g(int i10, int i11, int i12, CharSequence charSequence) {
        Throwable th2;
        CharSequence charSequence2;
        int i13;
        int i14;
        AbstractC4949i[] abstractC4949iArr;
        int spanStart;
        C18623c.m24752g("Not initialized yet", m12124c() == 1);
        if (i10 < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        C18623c.m24749d("start should be <= than end", i10 <= i11);
        C4956p c4956p = null;
        if (charSequence == null) {
            return null;
        }
        C18623c.m24749d("start should be < than charSequence length", i10 <= charSequence.length());
        C18623c.m24749d("end should be < than charSequence length", i11 <= charSequence.length());
        if (charSequence.length() == 0 || i10 == i11) {
            return charSequence;
        }
        boolean z10 = i12 == 1;
        C4948h c4948h = this.f31281e.f31286b;
        c4948h.getClass();
        boolean z11 = charSequence instanceof C4953m;
        if (z11) {
            ((C4953m) charSequence).m7190a();
        }
        if (z11) {
            c4956p = new C4956p((Spannable) charSequence);
            if (c4956p != null) {
                for (AbstractC4949i abstractC4949i : abstractC4949iArr) {
                    spanStart = c4956p.f16680b.getSpanStart(abstractC4949i);
                    int spanEnd = c4956p.f16680b.getSpanEnd(abstractC4949i);
                    if (spanStart != i11) {
                        c4956p.removeSpan(abstractC4949i);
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
            ((C4953m) charSequence2).m7191b();
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    c4956p = new C4956p((Spannable) charSequence);
                } catch (Throwable th3) {
                    th = th3;
                    charSequence2 = charSequence;
                    th2 = th;
                    if (!z11) {
                        throw th2;
                    }
                    ((C4953m) charSequence2).m7191b();
                    throw th2;
                }
            } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i10 - 1, i11 + 1, AbstractC4949i.class) <= i11) {
                c4956p = new C4956p();
                c4956p.f16679a = false;
                c4956p.f16680b = new SpannableString(charSequence);
            }
            if (c4956p != null && (abstractC4949iArr = (AbstractC4949i[]) c4956p.f16680b.getSpans(i10, i11, AbstractC4949i.class)) != null && abstractC4949iArr.length > 0) {
                while (i < r2) {
                    spanStart = c4956p.f16680b.getSpanStart(abstractC4949i);
                    int spanEnd2 = c4956p.f16680b.getSpanEnd(abstractC4949i);
                    if (spanStart != i11) {
                        c4956p.removeSpan(abstractC4949i);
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
                    C4956p c4956p2 = (C4956p) c4948h.m7184c(charSequence2, i13, i14, Log.LOG_LEVEL_OFF, z10, new C4948h.a(c4956p, c4948h.f16643a));
                    if (c4956p2 != null) {
                        Spannable spannable = c4956p2.f16680b;
                        if (z11) {
                            ((C4953m) charSequence2).m7191b();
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
                    ((C4953m) charSequence2).m7191b();
                    throw th2;
                }
            }
            ((C4953m) charSequence2).m7191b();
            return charSequence2;
        } catch (Throwable th5) {
            th2 = th5;
            charSequence2 = charSequence;
        }
        if (!z11) {
            throw th2;
        }
        ((C4953m) charSequence2).m7191b();
        throw th2;
    }

    /* JADX INFO: renamed from: h */
    public final void m12128h(e eVar) {
        C18623c.m24751f(eVar, "initCallback cannot be null");
        this.f31277a.writeLock().lock();
        try {
            if (this.f31279c == 1 || this.f31279c == 2) {
                this.f31280d.post(new f(Arrays.asList(eVar), this.f31279c, null));
            } else {
                this.f31278b.add(eVar);
            }
        } finally {
            this.f31277a.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m12129i(EditorInfo editorInfo) {
        if (m12124c() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        a aVar = this.f31281e;
        aVar.getClass();
        Bundle bundle = editorInfo.extras;
        C5725b c5725b = aVar.f31287c.f16664a;
        int iM8292a = c5725b.m8292a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iM8292a != 0 ? c5725b.f19344b.getInt(iM8292a + c5725b.f19343a) : 0);
        Bundle bundle2 = editorInfo.extras;
        aVar.f31288a.getClass();
        bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {
        /* JADX INFO: renamed from: a */
        public void mo3118a() {
        }

        /* JADX INFO: renamed from: b */
        public void mo3119b() {
        }
    }
}
