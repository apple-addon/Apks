package p025B3;

import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0876h;
import p195J3.InterfaceC2489b;
import p413Tf.InterfaceC6463e;
import p452Ve.InterfaceC7196f;
import p712ja.C19412Y;
import p865s3.AbstractC23015a;
import p890u3.C23411d;

/* JADX INFO: renamed from: B3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0230b implements InterfaceC6463e, C0549w.a, InterfaceC0873e, InterfaceC0876h, InterfaceC7196f {
    /* JADX INFO: renamed from: a */
    public static String m479a(String str, int i10, String str2, int i11, String str3) {
        return str + i10 + str2 + i11 + str3;
    }

    /* JADX INFO: renamed from: b */
    public static C23411d m480b(AbstractC23015a abstractC23015a, String str, C9167f0 c9167f0, C9165e0.c cVar, AbstractC23015a abstractC23015a2) {
        C19981l.m26525g(abstractC23015a, str);
        return new C23411d(c9167f0, cVar, abstractC23015a2);
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        MediaLibrary.EnumC10496a behavior = (MediaLibrary.EnumC10496a) obj;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        if (behavior == null) {
            behavior = MediaLibrary.EnumC10496a.AddToFavoritesBehaviorUndecided;
        }
        C19412Y c19412y = C19412Y.f62180a;
        C19981l.m26525g(behavior, "behavior");
        C19412Y.f62180a.getClass();
        C19412Y.m25741j().m25683h(C19412Y.f62168D, Integer.valueOf(behavior.ordinal()));
    }

    @Override // p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        return Integer.valueOf(((C0229a) obj).f830r);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    @Override // p083Dh.InterfaceC0876h
    public boolean test(Object obj) {
        return !((List) obj).isEmpty();
    }

    @Override // p452Ve.InterfaceC7196f
    public void onFailure(Exception exc) {
    }
}
