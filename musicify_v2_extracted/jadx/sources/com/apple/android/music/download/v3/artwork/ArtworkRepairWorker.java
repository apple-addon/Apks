package com.apple.android.music.download.v3.artwork;

import Ah.b;
import Dh.e;
import Hh.i;
import O7.d;
import O7.g;
import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.library.a;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p522zh.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00020\u00050\u0004B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/apple/android/music/download/v3/artwork/ArtworkRepairWorker;", "Landroidx/work/Worker;", "LDh/e;", "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;", "Lzh/k;", "LO7/d;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArtworkRepairWorker extends Worker implements e<MediaLibrary.MediaLibraryState>, k<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f43057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f43058b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArtworkRepairWorker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        l.g(context, "context");
        l.g(workerParams, "workerParams");
    }

    @Override // p522zh.k
    public final void a(b disposable) {
        l.g(disposable, "disposable");
        this.f43058b = disposable;
    }

    @Override // Dh.e
    public final void accept(MediaLibrary.MediaLibraryState mediaLibraryState) {
        i iVar;
        MediaLibrary.MediaLibraryState mediaLibraryState2 = mediaLibraryState;
        l.g(mediaLibraryState2, "mediaLibraryState");
        if (mediaLibraryState2 != MediaLibrary.MediaLibraryState.INITIALIZED) {
            if (mediaLibraryState2 != MediaLibrary.MediaLibraryState.ERROR || (iVar = this.f43057a) == null) {
                return;
            }
            Eh.b.a(iVar);
            return;
        }
        g.c().g();
        g.c().f14795e.d(this);
        g.c().e();
        i iVar2 = this.f43057a;
        if (iVar2 != null) {
            Eh.b.a(iVar2);
        }
    }

    @Override // p522zh.k
    public final void b() {
        i iVar = this.f43057a;
        if (iVar != null) {
            Eh.b.a(iVar);
        }
        b bVar = this.f43058b;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // p522zh.k
    public final void c(d dVar) {
        d event = dVar;
        l.g(event, "event");
        int i10 = event.f14783a;
        if (i10 != 2) {
            if (i10 != 4) {
                return;
            }
            b bVar = this.f43058b;
            if (bVar != null) {
                bVar.dispose();
            }
            this.f43058b = null;
            return;
        }
        if (event.f14784b > 0) {
            g.c().d(event.f14785c);
            return;
        }
        b bVar2 = this.f43058b;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        this.f43058b = null;
    }

    @Override // androidx.work.Worker
    public final c.a doWork() {
        MediaLibrary mediaLibraryD0 = a.d0();
        if (mediaLibraryD0 == null) {
            return new c.a.C0408a();
        }
        a aVar = (a) mediaLibraryD0;
        MediaLibrary.MediaLibraryState mediaLibraryState = aVar.f37779h;
        Objects.toString(mediaLibraryState);
        if (mediaLibraryState == MediaLibrary.MediaLibraryState.ERROR) {
            return new c.a.C0408a();
        }
        if (mediaLibraryState == MediaLibrary.MediaLibraryState.INITIALIZED) {
            g.c().g();
            g.c().f14795e.d(this);
            g.c().e();
        } else {
            this.f43057a = aVar.f37786p.l(Wh.a.f25062c).j(this, Fh.a.f4432e);
        }
        return new c.a.C0409c();
    }

    @Override // p522zh.k
    public final void onError(Throwable e10) {
        l.g(e10, "e");
        b bVar = this.f43058b;
        if (bVar != null) {
            bVar.dispose();
        }
        this.f43058b = null;
    }
}
