package p565b7;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.MediaEntity;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;

/* JADX INFO: renamed from: b7.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.MediaItemGenerator", m24904f = "MediaItemGenerator.kt", m24905l = {94, 99}, m24906m = "convertMediaEntity")
public final class C9799D extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9803H f35669a;

    /* JADX INFO: renamed from: b */
    public MediaEntity f35670b;

    /* JADX INFO: renamed from: c */
    public Bundle f35671c;

    /* JADX INFO: renamed from: d */
    public List f35672d;

    /* JADX INFO: renamed from: e */
    public String f35673e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f35674f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C9803H f35675g;

    /* JADX INFO: renamed from: h */
    public int f35676h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9799D(C9803H c9803h, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35675g = c9803h;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35674f = obj;
        this.f35676h |= Integer.MIN_VALUE;
        return this.f35675g.m14137d(null, null, null, this);
    }
}
