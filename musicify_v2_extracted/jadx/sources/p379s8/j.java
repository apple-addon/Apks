package p379s8;

import D9.n;
import F9.o;
import Nj.C1699g;
import Nj.C1708k0;
import Nj.G;
import Nj.Y;
import android.content.Context;
import android.os.Environment;
import com.apple.android.mediaservices.utils.b;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.download.a;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.BR;
import java.io.File;
import java.io.IOException;
import java.util.Objects;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p179i7.g;
import p179i7.h;
import p202ja.J;
import p279n9.d;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f75496a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f75497b = new d();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends File {
        private static final long serialVersionUID = 1;

        public a(File file, String str) {
            super(file, str);
            a(this);
        }

        public static void a(a aVar) {
            if (l.c(aVar.getName(), "AppleMusic") && aVar.exists() && aVar.isDirectory()) {
                J.f60481a.getClass();
                long jLongValue = ((Number) J.f().d(J.f60493n, 1234329L)).longValue();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                String string = AppleMusicApplication.a.a().getString(R.string.VAL_DEFAULT_LAST_MODIFIED);
                l.f(string, "getString(...)");
                if (jLongValue == Long.parseLong(string)) {
                    j jVar = j.f75496a;
                    aVar.getAbsolutePath();
                    File file = new File(aVar.getAbsolutePath() + System.currentTimeMillis());
                    aVar.renameTo(file);
                    aVar.mkdir();
                    j.c(file);
                    return;
                }
            }
            j jVar2 = j.f75496a;
            aVar.getAbsolutePath();
            aVar.e();
        }

        @Override // java.io.File
        public final boolean createNewFile() throws IOException {
            boolean zCreateNewFile = super.createNewFile();
            e();
            return zCreateNewFile;
        }

        @Override // java.io.File
        public final boolean delete() {
            boolean zDelete = super.delete();
            e();
            return zDelete;
        }

        public final void e() {
            if (l.c(getName(), "AppleMusic")) {
                long jLastModified = lastModified();
                J.f60481a.getClass();
                J.f().h(J.f60493n, Long.valueOf(jLastModified));
            }
        }

        @Override // java.io.File
        public final boolean mkdir() {
            boolean zMkdir = super.mkdir();
            e();
            return zMkdir;
        }

        @Override // java.io.File
        public final boolean mkdirs() {
            boolean zMkdirs = super.mkdirs();
            e();
            return zMkdirs;
        }

        @Override // java.io.File
        public final boolean renameTo(File newPath) {
            l.g(newPath, "newPath");
            boolean zRenameTo = super.renameTo(newPath);
            e();
            return zRenameTo;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.download.controller.LocalFileHelper$clearAllOfflineAssets$1", f = "LocalFileHelper.kt", l = {BR.hasOwnerRequestedToFollow}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f75498a;

        public c() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f75498a;
            if (i10 == 0) {
                r.b(obj);
                if (p279n9.d.f65794d == null) {
                    p279n9.d.f65794d = new p279n9.d();
                }
                l.d(p279n9.d.f65794d);
                this.f75498a = 1;
                p299o9.d.a().b().clear();
                if (Unit.f62964a == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public static final void a(Context context) {
        l.g(context, "context");
        File fileB = com.apple.android.music.download.a.b(context);
        if (fileB != null) {
            H1.a.h(fileB);
        }
        p398t8.e.f76164b.a().f76166a.clear();
        h.b().getClass();
        File fileG = p179i7.a.g();
        if (fileG.exists() && fileG.isDirectory()) {
            p179i7.a.b(fileG);
        }
        p179i7.a.f59678a = null;
        C1708k0 c1708k0 = C1708k0.f13636a;
        Xj.c cVar = Y.f13596a;
        C1699g.c(c1708k0, Xj.b.f26480b, null, new c(2, null), 2);
    }

    public static final void b(final Context context, final long j10, final int i10, final String str, n nVar) {
        l.g(context, "context");
        b bVar = nVar;
        if (nVar == null) {
            bVar = f75497b;
        }
        final b bVar2 = bVar;
        if (o.t() && o.r(i10)) {
            if (o.u(i10)) {
                o.d(i10, String.valueOf(j10), true).j(new Dh.e() { // from class: s8.h
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // Dh.e
                    public final void accept(Object obj) {
                        b bVar3 = (b) obj;
                        if (bVar3 == null || bVar3.b()) {
                            return;
                        }
                        Object objA = bVar3.a();
                        l.f(objA, "get(...)");
                        BaseContentItem baseContentItem = (BaseContentItem) objA;
                        j.f75496a.getClass();
                        baseContentItem.getTitle();
                        baseContentItem.getId();
                        baseContentItem.getPersistentId();
                        boolean z10 = baseContentItem instanceof PlaybackItem;
                        j.b bVar4 = bVar2;
                        if (z10) {
                            PlaybackItem playbackItem = (PlaybackItem) baseContentItem;
                            if (a.c(context, playbackItem, true, str)) {
                                p398t8.e.f76164b.a().d(String.valueOf(playbackItem.getPersistentId()));
                                if (d.f65794d == null) {
                                    d.f65794d = new d();
                                }
                                l.d(d.f65794d);
                                d.a(baseContentItem);
                                bVar4.a();
                                return;
                            }
                        }
                        bVar4.b();
                    }
                }, o.e());
                return;
            }
            try {
                o.g(i10, String.valueOf(j10)).j(new Dh.e() { // from class: s8.i
                    @Override // Dh.e
                    public final void accept(Object obj) {
                        b bVar3 = (b) obj;
                        if (bVar3 == null || bVar3.b()) {
                            return;
                        }
                        Object objA = bVar3.a();
                        l.e(objA, "null cannot be cast to non-null type com.apple.android.medialibrary.results.SVQueryResults");
                        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) objA;
                        j.f75496a.getClass();
                        lVar.getItemCount();
                        int itemCount = lVar.getItemCount();
                        boolean z10 = true;
                        for (int i11 = 0; i11 < itemCount; i11++) {
                            CollectionItemView itemAtIndex = lVar.getItemAtIndex(i11);
                            if (itemAtIndex instanceof PlaybackItem) {
                                PlaybackItem playbackItem = (PlaybackItem) itemAtIndex;
                                z10 = a.c(context, playbackItem, false, "deleteTrackAssetsFromDevice") && z10;
                                p398t8.e eVarA = p398t8.e.f76164b.a();
                                String string = Long.toString(playbackItem.getPersistentId());
                                l.f(string, "toString(...)");
                                eVarA.d(string);
                                if (d.f65794d == null) {
                                    d.f65794d = new d();
                                }
                                l.d(d.f65794d);
                                d.a(itemAtIndex);
                            }
                        }
                        lVar.release();
                        j.b bVar4 = bVar2;
                        if (z10) {
                            bVar4.a();
                        } else {
                            bVar4.b();
                        }
                        int i12 = i10;
                        long j11 = j10;
                        if (i12 != 3) {
                            if (i12 == 4) {
                                p398t8.e.f76164b.a().d(String.valueOf(j11));
                                return;
                            } else if (i12 != 5) {
                                return;
                            }
                        }
                        h hVarB = h.b();
                        hVarB.getClass();
                        hVarB.f59714a.submit(new g(j11));
                        p398t8.e.f76164b.a().d(String.valueOf(j11));
                    }
                }, o.e());
            } catch (Exception unused) {
                bVar2.b();
                Unit unit = Unit.f62964a;
            }
        }
    }

    public static final void c(File file) {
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
                    c(fileArrListFiles[i10]);
                } else {
                    fileArrListFiles[i10].delete();
                }
            }
        }
        file.delete();
    }

    public static a d() {
        File fileG = g();
        if (fileG == null) {
            return null;
        }
        fileG.getAbsolutePath();
        a aVar = new a(fileG, "AppleMusic");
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
        J.f60481a.getClass();
        J.f().h(J.f60492m, absolutePath);
        return aVar;
    }

    public static final a e() throws IOException {
        String strE = J.e();
        j jVar = f75496a;
        if (strE == null) {
            jVar.getClass();
            return d();
        }
        a aVar = new a(strE);
        a.a(aVar);
        if (aVar.exists() && aVar.canWrite()) {
            aVar.getAbsolutePath();
            return aVar;
        }
        jVar.getClass();
        return d();
    }

    public static final int f(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return 0;
        }
        Pattern patternCompile = Pattern.compile("([^\\s]+(\\.(m4p|m4a|m4v|mp4))$)");
        int iF = 0;
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                iF = f(file2) + iF;
            } else if (patternCompile.matcher(file2.getName()).matches()) {
                iF++;
            }
        }
        return iF;
    }

    public static final File g() {
        f75496a.getClass();
        if ("mounted".equals(Environment.getExternalStorageState())) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            File[] externalFilesDirs = AppleMusicApplication.a.a().getExternalFilesDirs(null);
            l.f(externalFilesDirs, "getExternalFilesDirs(...)");
            if (Environment.isExternalStorageRemovable()) {
                return externalFilesDirs[0];
            }
            if (externalFilesDirs.length > 1) {
                return externalFilesDirs[1];
            }
        }
        return null;
    }

    public static final boolean h() {
        f75496a.getClass();
        File fileG = g();
        Objects.toString(fileG);
        return fileG != null;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements b {
        @Override // s8.j.b
        public final void a() {
        }

        @Override // s8.j.b
        public final void b() {
        }
    }
}
