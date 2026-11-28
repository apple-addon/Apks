package com.apple.android.music.utils;

import ai.C8535l;
import ai.C8541r;
import ai.C8543t;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.text.format.DateFormat;
import android.view.View;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.MutableLiveData;
import bi.C10056H;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C10559F;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Movie;
import com.apple.android.music.model.TvEpisode;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.settings.fragment.C14809p;
import com.apple.android.music.shows.ShowAgeGateRatingDialog;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.format.DecimalStyle;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import je.C19515e;
import je.C19516f;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19971b;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p000A.C0002c;
import p067D1.C0748c;
import p067D1.C0767v;
import p149Gj.C1711b;
import p149Gj.C1723n;
import p149Gj.C1732w;
import p150H.C1787a;
import p155H4.C1893a;
import p177I6.C2282P;
import p195J3.C2495e;
import p195J3.C2525t;
import p196J4.C2638U;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p304Oa.C4438o;
import p306Oc.C4446c;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p368Rb.C5062h;
import p368Rb.C5063i;
import p487Xa.C7754c;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p546a7.ViewOnClickListenerC8430c;
import p625ei.C18312g;
import p679hi.InterfaceC18961a;
import p712ja.C19388L0;
import p712ja.C19404U;
import p712ja.C19418a1;
import p712ja.C19419b;
import p712ja.C19424c1;
import p753lh.C20390b;
import p766mb.C20602b;
import p803oi.InterfaceC21237p;
import p902ui.C23539j;

/* JADX INFO: renamed from: com.apple.android.music.utils.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15564i {

    /* JADX INFO: renamed from: a */
    public static final C15564i f52666a = new C15564i();

    /* JADX INFO: renamed from: b */
    public static final String f52667b = C15564i.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    public static volatile C15577o f52668c;

    /* JADX INFO: renamed from: d */
    public static final Pattern f52669d;

    /* JADX INFO: renamed from: e */
    public static final Pattern f52670e;

    /* JADX INFO: renamed from: f */
    public static final Pattern f52671f;

    /* JADX INFO: renamed from: g */
    public static final Pattern f52672g;

    /* JADX INFO: renamed from: h */
    public static volatile a<String> f52673h;

    /* JADX INFO: renamed from: i */
    public static final C8543t f52674i;

    /* JADX INFO: renamed from: com.apple.android.music.utils.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {

        /* JADX INFO: renamed from: a */
        public final String f52675a;

        public a(String str) {
            this.f52675a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f52675a, ((a) obj).f52675a);
        }

        public final int hashCode() {
            String str = this.f52675a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return "Box(value=" + ((Object) this.f52675a) + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.utils.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b ADD;
        public static final b DOWNLOAD;
        public static final b PLAY;

        static {
            b bVar = new b("ADD", 0);
            ADD = bVar;
            b bVar2 = new b("DOWNLOAD", 1);
            DOWNLOAD = bVar2;
            b bVar3 = new b("PLAY", 2);
            PLAY = bVar3;
            b[] bVarArr = {bVar, bVar2, bVar3};
            $VALUES = bVarArr;
            $ENTRIES = C17167h0.m21477e(bVarArr);
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f52676a;

        static {
            int[] iArr = new int[EnumC15481A0.values().length];
            try {
                iArr[EnumC15481A0.CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC15481A0.FILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC15481A0.REMOVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC15481A0.NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC15481A0.CANCEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[b.values().length];
            try {
                iArr2[b.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[b.PLAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[b.DOWNLOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            f52676a = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.i$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.utils.AppUtil$cipOfferProductCodeCollector$2$1", m24904f = "AppUtil.kt", m24905l = {1987}, m24906m = "invokeSuspend")
    public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f52677a;

        /* JADX INFO: renamed from: com.apple.android.music.utils.i$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public static final a<T> f52678a = new a<>();

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                String str = (String) obj;
                synchronized (C15564i.f52666a) {
                    C15564i.f52673h = new a<>(str);
                }
                return Unit.f64582a;
            }
        }

        public d() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f52677a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19418a1.f62237a.getClass();
                InterfaceC4864g interfaceC4864gM25760a = C19418a1.m25760a();
                InterfaceC4866h interfaceC4866h = a.f52678a;
                this.f52677a = 1;
                Object objCollect = interfaceC4864gM25760a.collect(new C19424c1.a(interfaceC4866h), this);
                if (objCollect != EnumC18475a.COROUTINE_SUSPENDED) {
                    objCollect = Unit.f64582a;
                }
                if (objCollect == enumC18475a) {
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

    static {
        Pattern patternCompile = Pattern.compile("[\\p{P}\\p{S}\\p{C}\\p{N}]+");
        C19981l.m26524f(patternCompile, "compile(...)");
        f52669d = patternCompile;
        Pattern patternCompile2 = Pattern.compile("\\p{Z}+");
        C19981l.m26524f(patternCompile2, "compile(...)");
        f52670e = patternCompile2;
        Pattern patternCompile3 = Pattern.compile("\\s+(?:[JS]R|I{1,3}|I[VX]|VI{0,3})$");
        C19981l.m26524f(patternCompile3, "compile(...)");
        f52671f = patternCompile3;
        Pattern patternCompile4 = Pattern.compile("^(\\p{L})[^\\s]*(?:\\s+(?:\\p{L}+\\s+(?=\\p{L}))?(?:(\\p{L})\\p{L}*)?)?$");
        C19981l.m26524f(patternCompile4, "compile(...)");
        f52672g = patternCompile4;
        C8535l.m11031b(new C5062h(4));
        f52674i = C8535l.m11031b(new C5063i(6));
    }

    /* JADX INFO: renamed from: A */
    public static final void m19412A(Context context, boolean z10) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15195c();
        if (C0767v.m1394e().m26791a().isLoggedIn()) {
            if (((C20602b) C4446c.m6770h().m26781f()).mo27165h(AppleMusicApplication.C10541a.m15193a())) {
                Map mapM14324s = C10056H.m14324s(new Pair("enabled", String.valueOf(z10)), new Pair("mode", String.valueOf(1)));
                C7858c c7858c = C4087Y.f13770a;
                C15497H.m19337a("AppleMusicApplication", ExecutorC7857b.f26834b, new C10559F(mapM14324s, null));
            }
        }
        PushNotificationsHandler.sendNotificationAllowExplicitRequest(context, z10);
        C19388L0.m25700g(z10);
        MediaPlaybackPreferences.getInstance().setExplicitContentAllowed(z10);
        C0767v.m1394e().m26793e().setExplicitContentState(!z10, C0767v.m1394e().m26791a().dsid());
    }

    /* JADX INFO: renamed from: B */
    public static void m19413B(AbstractC9138H abstractC9138H, Object obj) {
        C19981l.m26525g(abstractC9138H, "<this>");
        if (!(abstractC9138H instanceof MutableLiveData)) {
            Objects.toString(obj);
        } else if (C19981l.m26521c(Looper.myLooper(), Looper.getMainLooper())) {
            ((MutableLiveData) abstractC9138H).setValue(obj);
        } else {
            ((MutableLiveData) abstractC9138H).postValue(obj);
        }
    }

    /* JADX INFO: renamed from: C */
    public static final void m19414C(BaseActivity context, final C18312g c18312g, String str) {
        C19981l.m26525g(context, "context");
        ArrayList<C11378b.d> arrayList = new ArrayList<>(2);
        arrayList.add(new C11378b.d(context.getString(R.string.cancel), new View.OnClickListener() { // from class: com.apple.android.music.utils.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c18312g.resumeWith(Boolean.FALSE);
            }
        }));
        C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(context.getString(R.string.continue_button), new ViewOnClickListenerC8430c(c18312g, 1)));
        cVarM3638d.f41407b = str;
        cVarM3638d.f41408c = arrayList;
        C11378b.e eVar = C11378b.e.HORIZONTAL;
        if (eVar != null) {
            cVarM3638d.f41411f = eVar;
        }
        cVarM3638d.f41409d = false;
        C11378b.m15723e1(cVarM3638d).show(context.m12337M(), "b");
    }

    /* JADX INFO: renamed from: D */
    public static void m19415D(Context context, b bVar) {
        String strM3194b;
        String strM3194b2;
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if (bagConfigM3016b != null && bagConfigM3016b.getIsExplicitAgeVerificationRequired() && !C19388L0.m25698e()) {
            if (context instanceof BaseActivity) {
                BaseActivity baseActivity = (BaseActivity) context;
                C15504K0 c15504k0 = new C15504K0("korAgeVerificationUrl");
                c15504k0.f52523c = baseActivity.mo15980x0();
                baseActivity.mo15651q0(c15504k0);
                return;
            }
            return;
        }
        C14809p c14809p = new C14809p(context, new C2638U(bagConfigM3016b));
        int[] iArr = c.f52676a;
        int i10 = iArr[bVar.ordinal()];
        if (i10 == 1) {
            strM3194b = C1893a.m3194b(R.string.add_explicit_container_with_content_restriction_title, context, "getString(...)");
        } else if (i10 != 2) {
            strM3194b = i10 != 3 ? C1893a.m3194b(R.string.explicit_dialog_title_first_launch, context, "getString(...)") : C1893a.m3194b(R.string.download_explicit_container_with_content_restriction_title, context, "getString(...)");
        } else {
            strM3194b = C1893a.m3194b(R.string.play_explicit_container_with_content_restriction_title, context, "getString(...)");
        }
        if (C19404U.m25731c() || !C19981l.m26521c((String) C19388L0.m25696a().m25679d(C19388L0.f62085e, "-1"), "-1")) {
            int i11 = iArr[bVar.ordinal()];
            if (i11 == 1) {
                strM3194b2 = C1893a.m3194b(R.string.add_explicit_container_with_content_restriction_message_with_pin, context, "getString(...)");
            } else if (i11 != 2) {
                strM3194b2 = i11 != 3 ? C1893a.m3194b(R.string.explicit_dialog_desc_first_launch, context, "getString(...)") : C1893a.m3194b(R.string.download_explicit_container_with_content_restriction_action_with_pin, context, "getString(...)");
            } else {
                strM3194b2 = C1893a.m3194b(R.string.play_explicit_container_with_content_restriction_action_with_pin, context, "getString(...)");
            }
        } else {
            int i12 = iArr[bVar.ordinal()];
            if (i12 == 1) {
                strM3194b2 = C1893a.m3194b(R.string.add_explicit_container_with_content_restriction_message_without_pin, context, "getString(...)");
            } else if (i12 != 2) {
                strM3194b2 = i12 != 3 ? C1893a.m3194b(R.string.explicit_dialog_desc_first_launch, context, "getString(...)") : C1893a.m3194b(R.string.download_explicit_container_with_content_restriction_action_without_pin, context, "getString(...)");
            } else {
                strM3194b2 = C1893a.m3194b(R.string.play_explicit_container_with_content_restriction_action_without_pin, context, "getString(...)");
            }
        }
        c14809p.f41406a = strM3194b;
        c14809p.f41407b = strM3194b2;
        BaseActivity baseActivityM1398j = C0767v.m1398j(context);
        if (baseActivityM1398j != null) {
            c14809p.mo15725a().show(baseActivityM1398j.m12337M(), "b");
        }
    }

    /* JADX INFO: renamed from: E */
    public static void m19416E(Context context, boolean z10) {
        String string;
        String string2;
        C14809p c14809p = new C14809p(context, new C2525t());
        if (z10) {
            string = context.getResources().getString(R.string.show_download_explicit_container_with_content_restriction_title);
            string2 = context.getResources().getString(R.string.show_download_explicit_container_with_content_restriction_action_with_pin);
        } else {
            string = context.getResources().getString(R.string.show_play_explicit_container_with_content_restriction_title);
            string2 = context.getResources().getString(R.string.show_play_explicit_container_with_content_restriction_action_with_pin);
        }
        c14809p.f41406a = string;
        c14809p.f41407b = string2;
        C11378b c11378bMo15725a = c14809p.mo15725a();
        C19981l.m26523e(context, "null cannot be cast to non-null type com.apple.android.music.common.activity.BaseActivity");
        c11378bMo15725a.show(((BaseActivity) context).m12337M(), "b");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: F */
    public static final Object m19417F(String str, String str2, Continuation continuation) {
        C15581q c15581q;
        if (continuation instanceof C15581q) {
            c15581q = (C15581q) continuation;
            int i10 = c15581q.f52779b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15581q.f52779b = i10 - Integer.MIN_VALUE;
            } else {
                c15581q = new C15581q(continuation);
            }
        } else {
            c15581q = new C15581q(continuation);
        }
        Object objM6224f = c15581q.f52778a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15581q.f52779b;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM6224f);
                C7858c c7858c = C4087Y.f13770a;
                ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                C15583r c15583r = new C15583r(str, str2, null);
                c15581q.f52779b = 1;
                objM6224f = C4101g.m6224f(executorC7857b, c15583r, c15581q);
                if (objM6224f == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM6224f);
            }
            return (String) objM6224f;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: G */
    public static final String m19418G(String folderPath) {
        C19981l.m26525g(folderPath, "folderPath");
        try {
            String strConcat = folderPath.concat(".zip");
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(strConcat)));
            byte[] bArr = new byte[80000];
            File file = new File(folderPath);
            File[] fileArrListFiles = file.listFiles();
            file.getName();
            if (fileArrListFiles == null) {
                return null;
            }
            C19971b c19971bM1378s = C0748c.m1378s(fileArrListFiles);
            while (c19971bM1378s.hasNext()) {
                File file2 = (File) c19971bM1378s.next();
                if (file2.isDirectory()) {
                    file2.getAbsolutePath();
                } else {
                    file2.getName();
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream, 80000);
                    zipOutputStream.putNextEntry(new ZipEntry(file2.getName()));
                    while (true) {
                        int i10 = bufferedInputStream.read(bArr, 0, 80000);
                        if (i10 == -1) {
                            break;
                        }
                        zipOutputStream.write(bArr, 0, i10);
                    }
                    zipOutputStream.closeEntry();
                    fileInputStream.close();
                }
            }
            zipOutputStream.close();
            return strConcat;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m19419a() {
        return Character.toUpperCase("mix".charAt(0)) + "ix";
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x01f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:111:0x01f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:115:0x020b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0214  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b4 A[PHI: r2 r10 r11 r12 r13
      0x00b4: PHI (r2v15 com.apple.android.music.model.CollectionItemView) = (r2v14 com.apple.android.music.model.CollectionItemView), (r2v21 com.apple.android.music.model.CollectionItemView) binds: [B:31:0x00b2, B:47:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x00b4: PHI (r10v5 int) = (r10v4 int), (r10v10 int) binds: [B:31:0x00b2, B:47:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x00b4: PHI (r11v3 android.content.Context) = (r11v2 android.content.Context), (r11v17 android.content.Context) binds: [B:31:0x00b2, B:47:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x00b4: PHI (r12v3 boolean) = (r12v2 boolean), (r12v9 boolean) binds: [B:31:0x00b2, B:47:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x00b4: PHI (r13v3 boolean) = (r13v2 boolean), (r13v9 boolean) binds: [B:31:0x00b2, B:47:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6 A[PHI: r2 r10 r11 r12 r13
      0x00b6: PHI (r2v20 com.apple.android.music.model.CollectionItemView) = (r2v14 com.apple.android.music.model.CollectionItemView), (r2v21 com.apple.android.music.model.CollectionItemView) binds: [B:31:0x00b2, B:47:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x00b6: PHI (r10v9 int) = (r10v4 int), (r10v10 int) binds: [B:31:0x00b2, B:47:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x00b6: PHI (r11v16 android.content.Context) = (r11v2 android.content.Context), (r11v17 android.content.Context) binds: [B:31:0x00b2, B:47:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x00b6: PHI (r12v8 boolean) = (r12v2 boolean), (r12v9 boolean) binds: [B:31:0x00b2, B:47:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x00b6: PHI (r13v8 boolean) = (r13v2 boolean), (r13v9 boolean) binds: [B:31:0x00b2, B:47:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00be  */
    /* JADX WARN: Code duplicated, block: B:52:0x0112 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, java.lang.String] */
    /* JADX INFO: renamed from: b */
    public static final Object m19420b(CollectionItemView collectionItemView, Context context, boolean z10, boolean z11, AbstractC18775c abstractC18775c) {
        C15567j c15567j;
        CollectionItemView collectionItemView2;
        boolean z12;
        int i10;
        boolean z13;
        Context context2;
        int i11;
        Movie movie;
        int i12;
        int i13;
        BagConfig bagConfigM3016b;
        boolean z14;
        boolean zBooleanValue;
        String upperCase;
        Context context3;
        boolean z15;
        int iHashCode;
        C15564i c15564i;
        if (abstractC18775c instanceof C15567j) {
            c15567j = (C15567j) abstractC18775c;
            int i14 = c15567j.f52707g;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c15567j.f52707g = i14 - Integer.MIN_VALUE;
            } else {
                c15567j = new C15567j(abstractC18775c);
            }
        } else {
            c15567j = new C15567j(abstractC18775c);
        }
        Object obj = c15567j.f52706f;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i15 = c15567j.f52707g;
        if (i15 != 0) {
            if (i15 == 1) {
                i12 = c15567j.f52705e;
                z11 = c15567j.f52704d;
                z10 = c15567j.f52703c;
                context = (Context) c15567j.f52702b;
                collectionItemView2 = (CollectionItemView) c15567j.f52701a;
                C8541r.m11034b(obj);
                if (i12 <= ((Number) obj).intValue()) {
                    i13 = 1;
                } else {
                    i13 = 0;
                }
            } else if (i15 == 2) {
                i12 = c15567j.f52705e;
                z11 = c15567j.f52704d;
                z10 = c15567j.f52703c;
                context = (Context) c15567j.f52702b;
                collectionItemView2 = (CollectionItemView) c15567j.f52701a;
                C8541r.m11034b(obj);
                if (i12 <= ((Number) obj).intValue()) {
                    i13 = 1;
                } else {
                    i13 = 0;
                }
            } else {
                if (i15 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = c15567j.f52705e;
                z14 = c15567j.f52704d;
                z15 = c15567j.f52703c;
                context3 = (Context) c15567j.f52701a;
                C8541r.m11034b(obj);
            }
            zBooleanValue = ((Boolean) obj).booleanValue();
            Context context4 = context3;
            z13 = z15;
            context2 = context4;
            if (!zBooleanValue) {
                return Boolean.FALSE;
            }
            if (!z14) {
                return Boolean.valueOf(i10 != 0);
            }
            if (i10 == 0) {
                c15564i = f52666a;
                if (z13) {
                    C19981l.m26525g(context2, "context");
                    c15564i.getClass();
                    m19416E(context2, true);
                } else {
                    c15564i.getClass();
                    m19416E(context2, false);
                }
            }
            return Boolean.valueOf(i10 != 0);
        }
        C8541r.m11034b(obj);
        if (collectionItemView == null || !(collectionItemView instanceof TvEpisode)) {
            if (collectionItemView != null && (collectionItemView instanceof Movie)) {
                movie = (Movie) collectionItemView;
                if (movie.getContentRating() == null && movie.getContentRating().getValue() != null) {
                    int iIntValue = movie.getContentRating().getValue().intValue();
                    C19388L0 c19388l0 = C19388L0.f62081a;
                    c15567j.f52701a = collectionItemView;
                    c15567j.f52702b = context;
                    c15567j.f52703c = z10;
                    c15567j.f52704d = z11;
                    c15567j.f52705e = iIntValue;
                    c15567j.f52707g = 2;
                    Object objM25701b = c19388l0.m25701b(c15567j);
                    if (objM25701b != enumC18475a) {
                        collectionItemView2 = collectionItemView;
                        i12 = iIntValue;
                        obj = objM25701b;
                        if (i12 <= ((Number) obj).intValue()) {
                            i13 = 1;
                        } else {
                            i13 = 0;
                        }
                    }
                }
            }
            collectionItemView2 = collectionItemView;
            z12 = z11;
            i10 = 1;
            z13 = z10;
            context2 = context;
            i11 = 0;
            bagConfigM3016b = C1787a.m3016b();
            if (bagConfigM3016b != null || z13 || i10 == 0 || collectionItemView2 == null || collectionItemView2.isDownloaded()) {
                z14 = z12;
                zBooleanValue = true;
            } else {
                String ratingWarningTitle = bagConfigM3016b.getRatingWarningTitle();
                int ratingWarningThreshold = bagConfigM3016b.getRatingWarningThreshold();
                C19964F c19964f = new C19964F();
                ?? countryCode = bagConfigM3016b.getCountryCode();
                c19964f.f64587a = countryCode;
                if (countryCode == 0) {
                    c19964f.f64587a = C4438o.m6757h(context2);
                }
                c15567j.f52701a = context2;
                c15567j.f52702b = ratingWarningTitle;
                c15567j.f52703c = z13;
                c15567j.f52704d = z12;
                c15567j.f52705e = i10;
                c15567j.f52707g = 3;
                C18312g c18312g = new C18312g(C12957W.m16698c(c15567j));
                String str = (String) c19964f.f64587a;
                if (str != null) {
                    Locale locale = Locale.getDefault();
                    C19981l.m26524f(locale, "getDefault(...)");
                    upperCase = str.toUpperCase(locale);
                    C19981l.m26524f(upperCase, "toUpperCase(...)");
                } else {
                    upperCase = null;
                }
                if (upperCase == null || ((iHashCode = upperCase.hashCode()) == 2100 ? !upperCase.equals("AU") : !(iHashCode == 2177 ? upperCase.equals("DE") : iHashCode == 2307 ? upperCase.equals("HK") : iHashCode == 2317 && upperCase.equals("HU"))) || ratingWarningTitle.length() <= 0 || ratingWarningThreshold <= 0 || i11 < ratingWarningThreshold) {
                    c18312g.resumeWith(Boolean.TRUE);
                } else if (context2 instanceof BaseActivity) {
                    m19414C((BaseActivity) context2, c18312g, ratingWarningTitle);
                } else {
                    C20390b.m26863b().m26867f(new ShowAgeGateRatingDialog(c18312g, ratingWarningTitle));
                }
                Object objM24333a = c18312g.m24333a();
                if (objM24333a != enumC18475a) {
                    boolean z16 = z12;
                    obj = objM24333a;
                    z14 = z16;
                    boolean z17 = z13;
                    context3 = context2;
                    z15 = z17;
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    Context context5 = context3;
                    z13 = z15;
                    context2 = context5;
                }
            }
            if (!zBooleanValue) {
                return Boolean.FALSE;
            }
            if (!z14) {
                return Boolean.valueOf(i10 != 0);
            }
            if (i10 == 0) {
                c15564i = f52666a;
                if (z13) {
                    C19981l.m26525g(context2, "context");
                    c15564i.getClass();
                    m19416E(context2, true);
                } else {
                    c15564i.getClass();
                    m19416E(context2, false);
                }
            }
            return Boolean.valueOf(i10 != 0);
        }
        TvEpisode tvEpisode = (TvEpisode) collectionItemView;
        if (tvEpisode.getContentRating() == null || tvEpisode.getContentRating().getValue() == null) {
            if (collectionItemView != null) {
                movie = (Movie) collectionItemView;
                if (movie.getContentRating() == null) {
                }
            }
            collectionItemView2 = collectionItemView;
            z12 = z11;
            i10 = 1;
            z13 = z10;
            context2 = context;
            i11 = 0;
            bagConfigM3016b = C1787a.m3016b();
            if (bagConfigM3016b != null) {
            }
            z14 = z12;
            zBooleanValue = true;
            if (!zBooleanValue) {
                return Boolean.FALSE;
            }
            if (!z14) {
                return Boolean.valueOf(i10 != 0);
            }
            if (i10 == 0) {
                c15564i = f52666a;
                if (z13) {
                    C19981l.m26525g(context2, "context");
                    c15564i.getClass();
                    m19416E(context2, true);
                } else {
                    c15564i.getClass();
                    m19416E(context2, false);
                }
            }
            return Boolean.valueOf(i10 != 0);
        }
        int iIntValue2 = tvEpisode.getContentRating().getValue().intValue();
        C19388L0 c19388l1 = C19388L0.f62081a;
        c15567j.f52701a = collectionItemView;
        c15567j.f52702b = context;
        c15567j.f52703c = z10;
        c15567j.f52704d = z11;
        c15567j.f52705e = iIntValue2;
        c15567j.f52707g = 1;
        Object objM25702c = c19388l1.m25702c(c15567j);
        if (objM25702c != enumC18475a) {
            collectionItemView2 = collectionItemView;
            i12 = iIntValue2;
            obj = objM25702c;
            if (i12 <= ((Number) obj).intValue()) {
                i13 = 1;
            } else {
                i13 = 0;
            }
        }
        return enumC18475a;
        Context context6 = context;
        i11 = i12;
        i10 = i13;
        z12 = z11;
        z13 = z10;
        context2 = context6;
        bagConfigM3016b = C1787a.m3016b();
        if (bagConfigM3016b != null) {
        }
        z14 = z12;
        zBooleanValue = true;
        if (!zBooleanValue) {
            return Boolean.FALSE;
        }
        if (!z14) {
            return Boolean.valueOf(i10 != 0);
        }
        if (i10 == 0) {
            c15564i = f52666a;
            if (z13) {
                C19981l.m26525g(context2, "context");
                c15564i.getClass();
                m19416E(context2, true);
            } else {
                c15564i.getClass();
                m19416E(context2, false);
            }
        }
        return Boolean.valueOf(i10 != 0);
    }

    /* JADX INFO: renamed from: d */
    public static final void m19421d(File file) {
        if (file.exists() && file.isDirectory()) {
            C19971b c19971bM1378s = C0748c.m1378s(file.listFiles());
            while (c19971bM1378s.hasNext()) {
                File file2 = (File) c19971bM1378s.next();
                if (file2.isDirectory()) {
                    m19421d(file2);
                } else {
                    file.delete();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX INFO: renamed from: e */
    public static final boolean m19422e() {
        boolean z10;
        String strM26799k = C0767v.m1394e().m26799k();
        if (strM26799k != null) {
            boolean z11 = C1732w.m2973E(strM26799k, AccountStoreInterface.StoreFrontID.STOREFRONTID_TURKEY.getStoreFrontId(), false) || C1732w.m2973E(strM26799k, AccountStoreInterface.StoreFrontID.STOREFRONTID_GREECE.getStoreFrontId(), false);
            if (Locale.getDefault() == null || Locale.getDefault().getLanguage() == null) {
                z10 = false;
            } else {
                String language = Locale.getDefault().getLanguage();
                C19981l.m26524f(language, "getLanguage(...)");
                if (C1732w.m2973E(language, "en", false)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (z11 && !z10) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static final String m19423f(String name) {
        Collection collectionM14420G0;
        int length;
        C19981l.m26525g(name, "name");
        String strReplaceAll = f52670e.matcher(f52669d.matcher(name).replaceAll("")).replaceAll(" ");
        C19981l.m26522d(strReplaceAll);
        int length2 = strReplaceAll.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length2) {
            boolean z11 = C19981l.m26526h(strReplaceAll.charAt(!z10 ? i10 : length2), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length2--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String strReplaceAll2 = f52671f.matcher(strReplaceAll.subSequence(i10, length2 + 1).toString()).replaceAll("");
        C19981l.m26522d(strReplaceAll2);
        int length3 = strReplaceAll2.length() - 1;
        int i11 = 0;
        boolean z12 = false;
        while (i11 <= length3) {
            boolean z13 = C19981l.m26526h(strReplaceAll2.charAt(!z12 ? i11 : length3), 32) <= 0;
            if (z12) {
                if (!z13) {
                    break;
                }
                length3--;
            } else if (z13) {
                i11++;
            } else {
                z12 = true;
            }
        }
        String strReplaceAll3 = f52672g.matcher(strReplaceAll2.subSequence(i11, length3 + 1).toString()).replaceAll("$1$2");
        if (strReplaceAll3.length() > 2) {
            strReplaceAll3 = strReplaceAll3.substring(0, 2);
            C19981l.m26524f(strReplaceAll3, "substring(...)");
        }
        int length4 = name.length() - 1;
        int i12 = 0;
        boolean z14 = false;
        while (i12 <= length4) {
            boolean z15 = C19981l.m26526h(name.charAt(!z14 ? i12 : length4), 32) <= 0;
            if (z14) {
                if (!z15) {
                    break;
                }
                length4--;
            } else if (z15) {
                i12++;
            } else {
                z14 = true;
            }
        }
        String string = name.subSequence(i12, length4 + 1).toString();
        if (string.length() == 0) {
            length = 0;
        } else {
            List listM2941h = new C1723n("\\s+").m2941h(0, string);
            if (!listM2941h.isEmpty()) {
                ListIterator listIterator = listM2941h.listIterator(listM2941h.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        collectionM14420G0 = C10085x.f36819a;
                        break;
                    }
                    if (((String) listIterator.previous()).length() != 0) {
                        collectionM14420G0 = C10083v.m14420G0(listM2941h, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            } else {
                collectionM14420G0 = C10085x.f36819a;
                break;
            }
            length = collectionM14420G0.toArray(new String[0]).length;
        }
        if (length == 1 && strReplaceAll3.length() > 1) {
            strReplaceAll3 = strReplaceAll3.substring(0, 1);
            C19981l.m26524f(strReplaceAll3, "substring(...)");
        }
        Locale locale = Locale.getDefault();
        C19981l.m26524f(locale, "getDefault(...)");
        String upperCase = strReplaceAll3.toUpperCase(locale);
        C19981l.m26524f(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    /* JADX INFO: renamed from: g */
    public static final String m19424g() {
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate localDateNow = LocalDate.now();
        C19981l.m26524f(localDateNow, "now(...)");
        String str = localDateNow.format(dateTimeFormatterOfPattern);
        C19981l.m26524f(str, "format(...)");
        return str;
    }

    /* JADX INFO: renamed from: h */
    public static final LocalDate m19425h(String stringDate) {
        C19981l.m26525g(stringDate, "stringDate");
        LocalDate localDate = LocalDate.parse(stringDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        C19981l.m26524f(localDate, "parse(...)");
        return localDate;
    }

    /* JADX INFO: renamed from: i */
    public static final int m19426i() {
        BagConfig bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
        Objects.toString(bagConfigLastBagConfig);
        if (bagConfigLastBagConfig == null) {
            return 0;
        }
        if (bagConfigLastBagConfig.getIsExplicitOffCountryFlag()) {
            return 1;
        }
        return bagConfigLastBagConfig.getIsExplicitAgeVerificationRequired() ? 2 : 0;
    }

    /* JADX INFO: renamed from: j */
    public static final String m19427j() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15193a();
        UserProfile userProfileM10235c = C7754c.m10235c();
        if (userProfileM10235c != null) {
            return userProfileM10235c.getName();
        }
        Locale locale = Locale.getDefault();
        Objects.toString(locale);
        if (C19981l.m26521c(locale, Locale.SIMPLIFIED_CHINESE) || C19981l.m26521c(locale, Locale.TRADITIONAL_CHINESE) || C19981l.m26521c(locale, Locale.CHINESE)) {
            return C0002c.m10d(C0767v.m1394e().m26791a().userLastName(), C0767v.m1394e().m26791a().userFirstName());
        }
        return C19981l.m26521c(locale, Locale.JAPANESE) ? C2495e.m3980a(C0767v.m1394e().m26791a().userLastName(), " ", C0767v.m1394e().m26791a().userFirstName()) : C2495e.m3980a(C0767v.m1394e().m26791a().userFirstName(), " ", C0767v.m1394e().m26791a().userLastName());
    }

    /* JADX INFO: renamed from: k */
    public static final String m19428k(Context context, Date date) {
        C19981l.m26525g(context, "context");
        if (date == null) {
            return null;
        }
        double time = (new Date().getTime() - date.getTime()) / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        if (time < 0.0d) {
            time = 0.0d;
        }
        if (time < 60.0d) {
            return C1893a.m3194b(R.string.updated_seconds_ago, context, "getString(...)");
        }
        if (time < 3600.0d) {
            int i10 = (int) (time / 60.0d);
            if (i10 < 1) {
                i10 = 1;
            }
            if (i10 == 1) {
                return C1893a.m3194b(R.string.updated_minutes_ago_one, context, "getString(...)");
            }
            if (i10 == 2) {
                return C1893a.m3194b(R.string.updated_minutes_ago_two, context, "getString(...)");
            }
            String quantityString = context.getResources().getQuantityString(R.plurals.updated_minutes_ago, i10, Integer.valueOf(i10));
            C19981l.m26524f(quantityString, "getQuantityString(...)");
            return quantityString;
        }
        if (time < 86400.0d) {
            int i11 = (int) (time / 3600.0d);
            if (i11 < 1) {
                i11 = 1;
            }
            if (i11 == 1) {
                return C1893a.m3194b(R.string.updated_hours_ago_one, context, "getString(...)");
            }
            if (i11 == 2) {
                return C1893a.m3194b(R.string.updated_hours_ago_two, context, "getString(...)");
            }
            String quantityString2 = context.getResources().getQuantityString(R.plurals.updated_hours_ago, i11, Integer.valueOf(i11));
            C19981l.m26524f(quantityString2, "getQuantityString(...)");
            return quantityString2;
        }
        if (time < 604800.0d) {
            int i12 = (int) (time / 86400.0d);
            if (i12 < 1) {
                i12 = 1;
            }
            if (i12 == 1) {
                return C1893a.m3194b(R.string.updated_days_ago_one, context, "getString(...)");
            }
            if (i12 == 2) {
                return C1893a.m3194b(R.string.updated_days_ago_two, context, "getString(...)");
            }
            String quantityString3 = context.getResources().getQuantityString(R.plurals.updated_days_ago, i12, Integer.valueOf(i12));
            C19981l.m26524f(quantityString3, "getQuantityString(...)");
            return quantityString3;
        }
        if (time >= 2626559.9670410156d) {
            return "";
        }
        int iM29860h = C23539j.m29860h((int) (time / 604800.0d), 1, 4);
        if (iM29860h == 1) {
            return C1893a.m3194b(R.string.updated_weeks_ago_one, context, "getString(...)");
        }
        if (iM29860h == 2) {
            return C1893a.m3194b(R.string.updated_weeks_ago_two, context, "getString(...)");
        }
        String quantityString4 = context.getResources().getQuantityString(R.plurals.updated_weeks_ago, iM29860h, Integer.valueOf(iM29860h));
        C19981l.m26524f(quantityString4, "getQuantityString(...)");
        return quantityString4;
    }

    /* JADX INFO: renamed from: l */
    public static final String m19429l(String toEncrypt) {
        C19981l.m26525g(toEncrypt, "toEncrypt");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("md5");
            byte[] bytes = toEncrypt.getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : bArrDigest) {
                sb2.append(String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1)));
            }
            String string = sb2.toString();
            C19981l.m26524f(string, "toString(...)");
            Locale locale = Locale.getDefault();
            C19981l.m26524f(locale, "getDefault(...)");
            String lowerCase = string.toLowerCase(locale);
            C19981l.m26524f(lowerCase, "toLowerCase(...)");
            return lowerCase;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: m */
    public static final String m19430m(LocalDate localDate) {
        String str = localDate.format(DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(Locale.getDefault(), "MMMM d")).withDecimalStyle(DecimalStyle.of(Locale.getDefault())));
        C19981l.m26524f(str, "format(...)");
        return str;
    }

    /* JADX INFO: renamed from: n */
    public static final String m19431n(int i10, TextStyle textStyle) {
        C19981l.m26525g(textStyle, "textStyle");
        String displayName = Month.of(i10).getDisplayName(textStyle, Locale.getDefault());
        C19981l.m26524f(displayName, "getDisplayName(...)");
        return displayName;
    }

    /* JADX INFO: renamed from: o */
    public static final String m19432o(Context context, LocalDateTime localDateTime, boolean z10) {
        String str;
        C19981l.m26525g(context, "context");
        if (DateFormat.is24HourFormat(context)) {
            str = "H:mm";
        } else {
            str = (z10 && localDateTime.getMinute() == 0) ? "h a" : "h:mm a";
        }
        String str2 = localDateTime.format(DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(Locale.getDefault(), str), Locale.getDefault()).withDecimalStyle(DecimalStyle.of(Locale.getDefault())));
        C19981l.m26524f(str2, "format(...)");
        return str2;
    }

    /* JADX INFO: renamed from: p */
    public static final String m19433p(int i10) {
        String str = LocalDate.of(i10, 1, 1).format(DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(Locale.getDefault(), "yyyy"), Locale.getDefault()).withDecimalStyle(DecimalStyle.of(Locale.getDefault())));
        C19981l.m26524f(str, "format(...)");
        return str;
    }

    /* JADX INFO: renamed from: q */
    public static final String m19434q() {
        String explicitBadgeTreatment;
        BagConfig bagConfigM3016b = C1787a.m3016b();
        String str = " 🅴";
        if (bagConfigM3016b != null && (explicitBadgeTreatment = bagConfigM3016b.getExplicitBadgeTreatment()) != null && "korea".equalsIgnoreCase(explicitBadgeTreatment)) {
            str = " ⓳";
        }
        C19388L0 c19388l0 = C19388L0.f62081a;
        C19388L0.m25696a().m25683h(C19388L0.f62088h, str);
        return str;
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m19435r(Context context) {
        C19981l.m26525g(context, "context");
        return !(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f);
    }

    /* JADX INFO: renamed from: s */
    public static final EnumC15595x m19436s() {
        EnumC15595x enumC15595x;
        C19418a1.f62237a.getClass();
        boolean zBooleanValue = ((Boolean) C19418a1.m25769j().m25679d(C19418a1.f62246j, Boolean.FALSE)).booleanValue();
        C15564i c15564i = f52666a;
        if (!zBooleanValue || C0001b.m7g()) {
            String strM19444c = c15564i.m19444c();
            if (strM19444c == null) {
                enumC15595x = EnumC15595x.NOT_CIP_ELIGIBLE;
            } else {
                enumC15595x = strM19444c.equals("cip_code_engagementCheckInProgress") ? EnumC15595x.CIP_CHECK_IN_PROGRESS : EnumC15595x.CIP_ELIGIBLE;
            }
        } else {
            enumC15595x = EnumC15595x.HAS_CIP_LINKED_INDICATOR;
        }
        c15564i.m19444c();
        Objects.toString(enumC15595x);
        return enumC15595x;
    }

    /* JADX INFO: renamed from: t */
    public static final boolean m19437t() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15193a();
        return C7754c.m10237e();
    }

    /* JADX INFO: renamed from: u */
    public static final boolean m19438u() {
        BagConfig bagConfigM3016b = C1787a.m3016b();
        Uri redeemOfferUrl = bagConfigM3016b != null ? bagConfigM3016b.getRedeemOfferUrl() : null;
        boolean z10 = String.valueOf(redeemOfferUrl).length() > 0;
        Objects.toString(redeemOfferUrl);
        return z10;
    }

    /* JADX INFO: renamed from: v */
    public static final boolean m19439v(Context context) {
        C19981l.m26525g(context, "context");
        boolean zM19440w = m19440w(context);
        m19440w(context);
        BagConfig bagConfigM3016b = C1787a.m3016b();
        boolean zIsPanamaEnabledServerSide = bagConfigM3016b != null ? bagConfigM3016b.isPanamaEnabledServerSide() : false;
        if (zM19440w) {
            return zIsPanamaEnabledServerSide;
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public static final boolean m19440w(Context context) {
        C19515e c19515e = C19515e.f62742d;
        C19981l.m26524f(c19515e, "getInstance(...)");
        C19981l.m26522d(context);
        return c19515e.m25890b(context, C19516f.f62743a) == 0;
    }

    /* JADX INFO: renamed from: x */
    public static final boolean m19441x(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* JADX INFO: renamed from: y */
    public static final boolean m19442y(Context context) {
        C19981l.m26525g(context, "context");
        C19419b c19419b = C19419b.f62274a;
        c19419b.getClass();
        ((Number) C19419b.m25773a().m25679d(C19419b.f62279f, 0)).intValue();
        c19419b.getClass();
        Object objM25679d = C19419b.m25773a().m25679d(C19419b.f62275b, -1);
        if (((Number) objM25679d).intValue() < 0) {
            objM25679d = null;
        }
        Integer num = (Integer) objM25679d;
        c19419b.getClass();
        Object objM25679d2 = C19419b.m25773a().m25679d(C19419b.f62276c, -1);
        Integer num2 = (Integer) (((Number) objM25679d2).intValue() >= 0 ? objM25679d2 : null);
        C19981l.m26525g(f52666a, "<this>");
        if (num2 != null && num2.intValue() < 13) {
            return true;
        }
        if (num == null || num.intValue() < 13) {
            return C19418a1.m25765f();
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    public static final boolean m19443z() {
        long ageVerificationExpirationDate = MediaPlaybackPreferences.getInstance().getAgeVerificationExpirationDate();
        if (ageVerificationExpirationDate <= 0 || System.currentTimeMillis() >= ageVerificationExpirationDate) {
            return false;
        }
        System.currentTimeMillis();
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final String m19444c() {
        a<String> aVar = f52673h;
        if (aVar != null) {
            return aVar.f52675a;
        }
        synchronized (this) {
            a<String> aVar2 = f52673h;
            if (aVar2 != null) {
                return aVar2.f52675a;
            }
            C19418a1.f62237a.getClass();
            String str = (String) C19418a1.m25769j().m25679d(C19418a1.f62245i, "");
            if (str.length() == 0) {
                str = null;
            }
            f52673h = new a<>(str);
            return str;
        }
    }
}
