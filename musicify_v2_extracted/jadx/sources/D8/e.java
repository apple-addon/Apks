package D8;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.download.v3.lyrics.LyricsDownloader", f = "LyricsDownloader.kt", l = {125, 131, 132}, m = "writeLyricsDataToFile")
public final class e extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f2770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public File f2771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f2772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f2773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2774g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(c cVar, p150gi.c cVar2) {
        super(cVar2);
        this.f2773f = cVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f2772e = obj;
        this.f2774g |= Integer.MIN_VALUE;
        return c.a(this.f2773f, null, null, this);
    }
}
