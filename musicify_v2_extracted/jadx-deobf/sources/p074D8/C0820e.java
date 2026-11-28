package p074D8;

import android.content.Context;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.io.File;

/* JADX INFO: renamed from: D8.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.download.v3.lyrics.LyricsDownloader", m24904f = "LyricsDownloader.kt", m24905l = {125, 131, 132}, m24906m = "writeLyricsDataToFile")
public final class C0820e extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public String f2770a;

    /* JADX INFO: renamed from: b */
    public String f2771b;

    /* JADX INFO: renamed from: c */
    public Context f2772c;

    /* JADX INFO: renamed from: d */
    public File f2773d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f2774e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0818c f2775f;

    /* JADX INFO: renamed from: g */
    public int f2776g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0820e(C0818c c0818c, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f2775f = c0818c;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f2774e = obj;
        this.f2776g |= Integer.MIN_VALUE;
        return C0818c.m1464a(this.f2775f, null, null, this);
    }
}
