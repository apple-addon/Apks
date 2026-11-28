package p870s8;

import ai.C8541r;
import android.content.Context;
import android.os.Environment;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.download.C12348a;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.File;
import java.io.IOException;
import java.util.Objects;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p075D9.C0837n;
import p083Dh.InterfaceC0873e;
import p118F9.C1369o;
import p152H1.C1865a;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.C4110k0;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p689i7.C19116a;
import p689i7.C19123h;
import p689i7.RunnableC19122g;
import p712ja.C19383J;
import p778n9.C20770d;
import p794o9.C21141d;
import p803oi.InterfaceC21237p;
import p881t8.C23304e;

/* JADX INFO: renamed from: s8.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23128j {

    /* JADX INFO: renamed from: a */
    public static final C23128j f77228a = new C23128j();

    /* JADX INFO: renamed from: b */
    public static final d f77229b = new d();

    /* JADX INFO: renamed from: s8.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends File {
        private static final long serialVersionUID = 1;

        public a(File file, String str) {
            super(file, str);
            m29428a(this);
        }

        /* JADX INFO: renamed from: a */
        public static void m29428a(a aVar) {
            if (C19981l.m26521c(aVar.getName(), "AppleMusic") && aVar.exists() && aVar.isDirectory()) {
                C19383J.f62054a.getClass();
                long jLongValue = ((Number) C19383J.m25690f().m25679d(C19383J.f62067n, 1234329L)).longValue();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                String string = AppleMusicApplication.C10541a.m15193a().getString(R.string.VAL_DEFAULT_LAST_MODIFIED);
                C19981l.m26524f(string, "getString(...)");
                if (jLongValue == Long.parseLong(string)) {
                    C23128j c23128j = C23128j.f77228a;
                    aVar.getAbsolutePath();
                    File file = new File(aVar.getAbsolutePath() + System.currentTimeMillis());
                    aVar.renameTo(file);
                    aVar.mkdir();
                    C23128j.m29422c(file);
                    return;
                }
            }
            C23128j c23128j2 = C23128j.f77228a;
            aVar.getAbsolutePath();
            aVar.m29429e();
        }

        @Override // java.io.File
        public final boolean createNewFile() throws IOException {
            boolean zCreateNewFile = super.createNewFile();
            m29429e();
            return zCreateNewFile;
        }

        @Override // java.io.File
        public final boolean delete() {
            boolean zDelete = super.delete();
            m29429e();
            return zDelete;
        }

        /* JADX INFO: renamed from: e */
        public final void m29429e() {
            if (C19981l.m26521c(getName(), "AppleMusic")) {
                long jLastModified = lastModified();
                C19383J.f62054a.getClass();
                C19383J.m25690f().m25683h(C19383J.f62067n, Long.valueOf(jLastModified));
            }
        }

        @Override // java.io.File
        public final boolean mkdir() {
            boolean zMkdir = super.mkdir();
            m29429e();
            return zMkdir;
        }

        @Override // java.io.File
        public final boolean mkdirs() {
            boolean zMkdirs = super.mkdirs();
            m29429e();
            return zMkdirs;
        }

        @Override // java.io.File
        public final boolean renameTo(File newPath) {
            C19981l.m26525g(newPath, "newPath");
            boolean zRenameTo = super.renameTo(newPath);
            m29429e();
            return zRenameTo;
        }
    }

    /* JADX INFO: renamed from: s8.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo1489a();

        /* JADX INFO: renamed from: b */
        void mo1490b();
    }

    /* JADX INFO: renamed from: s8.j$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.download.controller.LocalFileHelper$clearAllOfflineAssets$1", m24904f = "LocalFileHelper.kt", m24905l = {C13449BR.hasOwnerRequestedToFollow}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f77230a;

        public c() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f77230a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                if (C20770d.f67450d == null) {
                    C20770d.f67450d = new C20770d();
                }
                C19981l.m26522d(C20770d.f67450d);
                this.f77230a = 1;
                C21141d.m27856a().mo16861b().clear();
                if (Unit.f64582a == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m29420a(Context context) {
        C19981l.m26525g(context, "context");
        File fileM16286b = C12348a.m16286b(context);
        if (fileM16286b != null) {
            C1865a.m3092h(fileM16286b);
        }
        C23304e.f77909b.m29612a().f77911a.clear();
        C19123h.m25356b().getClass();
        File fileM25329g = C19116a.m25329g();
        if (fileM25329g.exists() && fileM25329g.isDirectory()) {
            C19116a.m25324b(fileM25329g);
        }
        C19116a.f61246a = null;
        C4110k0 c4110k0 = C4110k0.f13810a;
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c4110k0, ExecutorC7857b.f26834b, null, new c(2, null), 2);
    }

    /* JADX INFO: renamed from: b */
    public static final void m29421b(final Context context, final long j10, final int i10, final String str, C0837n c0837n) {
        C19981l.m26525g(context, "context");
        b bVar = c0837n;
        if (c0837n == null) {
            bVar = f77229b;
        }
        final b bVar2 = bVar;
        if (C1369o.m2323t() && C1369o.m2321r(i10)) {
            if (C1369o.m2324u(i10)) {
                C1369o.m2307d(i10, String.valueOf(j10), true).m32295j(new InterfaceC0873e() { // from class: s8.h
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p083Dh.InterfaceC0873e
                    public final void accept(Object obj) {
                        C10530b c10530b = (C10530b) obj;
                        if (c10530b == null || c10530b.m15175b()) {
                            return;
                        }
                        Object objM15174a = c10530b.m15174a();
                        C19981l.m26524f(objM15174a, "get(...)");
                        BaseContentItem baseContentItem = (BaseContentItem) objM15174a;
                        C23128j.f77228a.getClass();
                        baseContentItem.getTitle();
                        baseContentItem.getId();
                        baseContentItem.getPersistentId();
                        boolean z10 = baseContentItem instanceof PlaybackItem;
                        C23128j.b bVar3 = bVar2;
                        if (z10) {
                            PlaybackItem playbackItem = (PlaybackItem) baseContentItem;
                            if (C12348a.m16287c(context, playbackItem, true, str)) {
                                C23304e.f77909b.m29612a().m29610d(String.valueOf(playbackItem.getPersistentId()));
                                if (C20770d.f67450d == null) {
                                    C20770d.f67450d = new C20770d();
                                }
                                C19981l.m26522d(C20770d.f67450d);
                                C20770d.m27362a(baseContentItem);
                                bVar3.mo1489a();
                                return;
                            }
                        }
                        bVar3.mo1490b();
                    }
                }, C1369o.m2308e());
                return;
            }
            try {
                C1369o.m2310g(i10, String.valueOf(j10)).m32295j(new InterfaceC0873e() { // from class: s8.i
                    @Override // p083Dh.InterfaceC0873e
                    public final void accept(Object obj) {
                        C10530b c10530b = (C10530b) obj;
                        if (c10530b == null || c10530b.m15175b()) {
                            return;
                        }
                        Object objM15174a = c10530b.m15174a();
                        C19981l.m26523e(objM15174a, "null cannot be cast to non-null type com.apple.android.medialibrary.results.SVQueryResults");
                        AbstractC10525l abstractC10525l = (AbstractC10525l) objM15174a;
                        C23128j.f77228a.getClass();
                        abstractC10525l.getItemCount();
                        int itemCount = abstractC10525l.getItemCount();
                        boolean z10 = true;
                        for (int i11 = 0; i11 < itemCount; i11++) {
                            CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(i11);
                            if (itemAtIndex instanceof PlaybackItem) {
                                PlaybackItem playbackItem = (PlaybackItem) itemAtIndex;
                                z10 = C12348a.m16287c(context, playbackItem, false, "deleteTrackAssetsFromDevice") && z10;
                                C23304e c23304eM29612a = C23304e.f77909b.m29612a();
                                String string = Long.toString(playbackItem.getPersistentId());
                                C19981l.m26524f(string, "toString(...)");
                                c23304eM29612a.m29610d(string);
                                if (C20770d.f67450d == null) {
                                    C20770d.f67450d = new C20770d();
                                }
                                C19981l.m26522d(C20770d.f67450d);
                                C20770d.m27362a(itemAtIndex);
                            }
                        }
                        abstractC10525l.release();
                        C23128j.b bVar3 = bVar2;
                        if (z10) {
                            bVar3.mo1489a();
                        } else {
                            bVar3.mo1490b();
                        }
                        int i12 = i10;
                        long j11 = j10;
                        if (i12 != 3) {
                            if (i12 == 4) {
                                C23304e.f77909b.m29612a().m29610d(String.valueOf(j11));
                                return;
                            } else if (i12 != 5) {
                                return;
                            }
                        }
                        C19123h c19123hM25356b = C19123h.m25356b();
                        c19123hM25356b.getClass();
                        c19123hM25356b.f61282a.submit(new RunnableC19122g(j11));
                        C23304e.f77909b.m29612a().m29610d(String.valueOf(j11));
                    }
                }, C1369o.m2308e());
            } catch (Exception unused) {
                bVar2.mo1490b();
                Unit unit = Unit.f64582a;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m29422c(File file) {
        if (file == null) {
            return;
        }
        file.getAbsolutePath();
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            int length = fileArrListFiles.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (fileArrListFiles[i10].isDirectory()) {
                    m29422c(fileArrListFiles[i10]);
                } else {
                    fileArrListFiles[i10].delete();
                }
            }
        }
        file.delete();
    }

    /* JADX INFO: renamed from: d */
    public static a m29423d() {
        File fileM29426g = m29426g();
        if (fileM29426g == null) {
            return null;
        }
        fileM29426g.getAbsolutePath();
        a aVar = new a(fileM29426g, "AppleMusic");
        if (!aVar.exists()) {
            aVar.mkdirs();
        }
        a aVar2 = new a(aVar, ".nomedia");
        if (!aVar2.exists()) {
            try {
                aVar2.createNewFile();
            } catch (IOException e10) {
                e10.toString();
            }
        }
        String absolutePath = aVar.getAbsolutePath();
        C19383J.f62054a.getClass();
        C19383J.m25690f().m25683h(C19383J.f62066m, absolutePath);
        return aVar;
    }

    /* JADX INFO: renamed from: e */
    public static final a m29424e() throws IOException {
        String strM25689e = C19383J.m25689e();
        C23128j c23128j = f77228a;
        if (strM25689e == null) {
            c23128j.getClass();
            return m29423d();
        }
        a aVar = new a(strM25689e);
        a.m29428a(aVar);
        if (aVar.exists() && aVar.canWrite()) {
            aVar.getAbsolutePath();
            return aVar;
        }
        c23128j.getClass();
        return m29423d();
    }

    /* JADX INFO: renamed from: f */
    public static final int m29425f(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return 0;
        }
        Pattern patternCompile = Pattern.compile("([^\\s]+(\\.(m4p|m4a|m4v|mp4))$)");
        int iM29425f = 0;
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                iM29425f = m29425f(file2) + iM29425f;
            } else if (patternCompile.matcher(file2.getName()).matches()) {
                iM29425f++;
            }
        }
        return iM29425f;
    }

    /* JADX INFO: renamed from: g */
    public static final File m29426g() {
        f77228a.getClass();
        if ("mounted".equals(Environment.getExternalStorageState())) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            File[] externalFilesDirs = AppleMusicApplication.C10541a.m15193a().getExternalFilesDirs(null);
            C19981l.m26524f(externalFilesDirs, "getExternalFilesDirs(...)");
            if (Environment.isExternalStorageRemovable()) {
                return externalFilesDirs[0];
            }
            if (externalFilesDirs.length > 1) {
                return externalFilesDirs[1];
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m29427h() {
        f77228a.getClass();
        File fileM29426g = m29426g();
        Objects.toString(fileM29426g);
        return fileM29426g != null;
    }

    /* JADX INFO: renamed from: s8.j$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements b {
        @Override // p870s8.C23128j.b
        /* JADX INFO: renamed from: a */
        public final void mo1489a() {
        }

        @Override // p870s8.C23128j.b
        /* JADX INFO: renamed from: b */
        public final void mo1490b() {
        }
    }
}
