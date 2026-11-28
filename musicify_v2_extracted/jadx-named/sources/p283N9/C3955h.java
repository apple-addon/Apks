package p283N9;

import ai.C8541r;
import android.net.Uri;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.R;
import com.apple.android.music.common.EnumC12179z;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.navigation.deeplink.C13397e;
import com.apple.android.music.navigation.deeplink.C13402j;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p149Gj.C1731v;
import p170I.C2087X0;
import p196J4.C2806x;
import p292Nj.C4073Q0;
import p292Nj.C4076S0;
import p292Nj.C4101g;
import p692ia.C19132a;
import p803oi.InterfaceC21237p;
import p837qi.C22829a;

/* JADX INFO: renamed from: N9.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3955h {

    /* JADX INFO: renamed from: a */
    public static final C3955h f13516a;

    /* JADX INFO: renamed from: b */
    public static final C13402j f13517b;

    /* JADX INFO: renamed from: N9.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C19980k implements InterfaceC21237p<Uri, ActivityC9033t, Unit> {
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(Uri uri, ActivityC9033t activityC9033t) {
            Float fM2966p;
            Uri p8 = uri;
            ActivityC9033t p10 = activityC9033t;
            C19981l.m26525g(p8, "p0");
            C19981l.m26525g(p10, "p1");
            ((C3955h) this.receiver).getClass();
            String lastPathSegment = p8.getLastPathSegment();
            if (lastPathSegment == null) {
                p8.toString();
                C13397e.f46855a.getClass();
                C13397e.m16993d(p8, p10);
            } else {
                String queryParameter = p8.getQueryParameter("ts");
                C4101g.m6221c(C0911a.m1575g(p10), null, null, new C3951d(lastPathSegment, p10, p8, (queryParameter == null || (fM2966p = C1731v.m2966p(queryParameter)) == null) ? -1 : C22829a.m29134b(fM2966p.floatValue() * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE), null), 3);
            }
            return Unit.f64582a;
        }
    }

    static {
        C3955h c3955h = new C3955h();
        f13516a = c3955h;
        C19965G.f64588a.mo26494b(C3955h.class).mo26515i();
        f13517b = new C13402j(new String[]{"/lyrics/{id}"}, null, R.id.action_album_compose, EnumC12179z.NEW, null, null, new C3948a(new C2087X0(1), new a(2, c3955h, C3955h.class, "handleLyricsShareUri", "handleLyricsShareUri(Landroid/net/Uri;Landroidx/fragment/app/FragmentActivity;)V", 0)), null, null, null, null, null, 4018);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0075, code lost:
    
        if (r0 == r2) goto L26;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m6052a(C3955h c3955h, CollectionItemView collectionItemView, int i10, ActivityC9033t activityC9033t, AbstractC18775c abstractC18775c) {
        C3952e c3952e;
        CollectionItemView collectionItemView2;
        int i11;
        ActivityC9033t activityC9033t2;
        c3955h.getClass();
        if (abstractC18775c instanceof C3952e) {
            c3952e = (C3952e) abstractC18775c;
            int i12 = c3952e.f13507f;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c3952e.f13507f = i12 - Integer.MIN_VALUE;
            } else {
                c3952e = new C3952e(c3955h, abstractC18775c);
            }
        } else {
            c3952e = new C3952e(c3955h, abstractC18775c);
        }
        Object objM6183b = c3952e.f13505d;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i13 = c3952e.f13507f;
        try {
            if (i13 != 0) {
                if (i13 == 1) {
                    int i14 = c3952e.f13504c;
                    ActivityC9033t activityC9033t3 = c3952e.f13503b;
                    CollectionItemView collectionItemView3 = c3952e.f13502a;
                    C8541r.m11034b(objM6183b);
                    i11 = i14;
                    activityC9033t2 = activityC9033t3;
                    collectionItemView2 = collectionItemView3;
                } else {
                    if (i13 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(objM6183b);
                }
                return (String) objM6183b;
            }
            C8541r.m11034b(objM6183b);
            c3952e.f13502a = collectionItemView;
            c3952e.f13503b = activityC9033t;
            c3952e.f13504c = i10;
            c3952e.f13507f = 1;
            Object objM6053b = c3955h.m6053b(c3952e);
            if (objM6053b != obj) {
                collectionItemView2 = collectionItemView;
                i11 = i10;
                activityC9033t2 = activityC9033t;
                objM6183b = objM6053b;
            }
            return obj;
            C2806x c2806x = (C2806x) objM6183b;
            if (c2806x != null) {
                C3954g c3954g = new C3954g(c2806x, collectionItemView2, i11, activityC9033t2, null);
                c3952e.f13502a = null;
                c3952e.f13503b = null;
                c3952e.f13507f = 2;
                objM6183b = C4076S0.m6183b(30000L, c3954g, c3952e);
            }
        } catch (C4073Q0 unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m6053b(AbstractC18775c abstractC18775c) {
        C3949b c3949b;
        if (abstractC18775c instanceof C3949b) {
            c3949b = (C3949b) abstractC18775c;
            int i10 = c3949b.f13488c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3949b.f13488c = i10 - Integer.MIN_VALUE;
            } else {
                c3949b = new C3949b(this, abstractC18775c);
            }
        } else {
            c3949b = new C3949b(this, abstractC18775c);
        }
        Object objM6183b = c3949b.f13486a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3949b.f13488c;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM6183b);
                C2806x c2806x = C19132a.f61314f;
                if (c2806x != null) {
                    return c2806x;
                }
                C3950c c3950c = new C3950c(2, null);
                c3949b.f13488c = 1;
                objM6183b = C4076S0.m6183b(3000L, c3950c, c3949b);
                if (objM6183b == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM6183b);
            }
            return (C2806x) objM6183b;
        } catch (C4073Q0 unused) {
            return null;
        }
    }
}
