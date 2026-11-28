package com.apple.android.music.player2;

import ai.C8541r;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.navigation.fragment.C9274f;
import bi.C10080s;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.p586ui.modal.C15375H;
import com.apple.android.music.p586ui.modal.C15475x0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0310d0;
import p151H0.C1853i;
import p170I.C2044B0;
import p195J3.C2448C;
import p214K1.C3076h;
import p262M9.C3671p;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5589f1;
import p388Sa.C5810o;
import p438V0.C7017y;
import p520Z2.C8066I0;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p712ja.C19446l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p843r2.C22902c;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p920w0.C23958N2;
import p920w0.C23995S5;
import p920w0.C24154n4;
import p984z0.C25519E1;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.player2.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13995v {

    /* JADX INFO: renamed from: com.apple.android.music.player2.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ FullScreenVideoViewModel f48761a;

        public a(FullScreenVideoViewModel fullScreenVideoViewModel) {
            this.f48761a = fullScreenVideoViewModel;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C13995v.m17558a(this.f48761a.getBottomSheetMenuId(), interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.v$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player2.VideoBottomSheetContextMenuKt$VideoBottomSheetContextMenu$dismissBottomSheet$1$1$1", m24904f = "VideoBottomSheetContextMenu.kt", m24905l = {79}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f48762a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C24154n4 f48763b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C24154n4 c24154n4, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f48763b = c24154n4;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f48763b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f48762a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f48762a = 1;
                if (this.f48763b.m30409c(this) == enumC18475a) {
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

    /* JADX WARN: Code duplicated, block: B:30:0x00da  */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    public static final void m17558a(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        Object next;
        C25613q c25613q;
        C25550S0 c25550s0M31919a0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1838856908);
        if ((((c25613qMo31819i.mo31815e(i10) ? 4 : 2) | i11) & 3) != 2 || !c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31810P(-136600857);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            Object obj = objMo31795A;
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                ArrayList arrayList = new ArrayList();
                C10080s.m14401E(arrayList, EnumC13977m.values());
                C10080s.m14401E(arrayList, EnumC13983p.values());
                c25613qMo31819i.mo31830t(arrayList);
                obj = arrayList;
            }
            c25613qMo31819i.m31917Y(false);
            Iterator it = ((List) obj).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((InterfaceC13976l0) next).getId() != i10);
            InterfaceC13976l0 interfaceC13976l0 = (InterfaceC13976l0) next;
            Integer numValueOf = interfaceC13976l0 != null ? Integer.valueOf(interfaceC13976l0.getTitle()) : null;
            if (numValueOf != null) {
                C25613q c25613q2 = c25613qMo31819i;
                C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, numValueOf.intValue()), C5550O0.m8150h(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), 0.0f, C15375H.f52053a, 1), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36256j.m24823d(c25613qMo31819i), c25613q2, 48, 0, 130040);
                c25613q = c25613q2;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new C13993u(i10, i11);
            }
        }
        c25613qMo31819i.mo31803I();
        c25613q = c25613qMo31819i;
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C13993u(i10, i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m17559b(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(99832776);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            c25613qMo31819i.mo31810P(-761543887);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                Method enclosingMethod = b.class.getEnclosingMethod();
                objMo31795A = enclosingMethod != null ? enclosingMethod.getName() : null;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            final String str = (String) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            final FullScreenVideoViewModel fullScreenVideoViewModel = (FullScreenVideoViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(FullScreenVideoViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            final Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            C24154n4 c24154n4M30308f = C23958N2.m30308f(false, c25613qMo31819i, 0, 3);
            if (fullScreenVideoViewModel.getShowBottomSheet()) {
                fullScreenVideoViewModel.cancelFadePlayerControlsJob();
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (objMo31795A2 == c26305a) {
                    C25549S c25549s = C25555V.f87862a;
                    objMo31795A2 = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
                }
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A2;
                c25613qMo31819i.mo31810P(-761518114);
                Object objMo31795A3 = c25613qMo31819i.mo31795A();
                if (objMo31795A3 == c26305a) {
                    objMo31795A3 = new C9274f(interfaceC4052G, c24154n4M30308f, fullScreenVideoViewModel, 1);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                final InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A3;
                Object objM3855d = C2448C.m3855d(-761502606, c25613qMo31819i, false);
                if (objM3855d == c26305a) {
                    objM3855d = new InterfaceC21237p(str, interfaceC21222a, context) { // from class: com.apple.android.music.player2.t

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ InterfaceC21222a f48754b;

                        /* JADX INFO: renamed from: c */
                        public final /* synthetic */ Context f48755c;

                        {
                            this.f48754b = interfaceC21222a;
                            this.f48755c = context;
                        }

                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            InterfaceC13976l0 menu = (InterfaceC13976l0) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            C19981l.m26525g(menu, "menu");
                            EnumC13977m enumC13977m = EnumC13977m.OVERFLOW;
                            FullScreenVideoViewModel fullScreenVideoViewModel2 = this.f48753a;
                            if (menu != enumC13977m) {
                                EnumC13977m enumC13977m2 = EnumC13977m.LANGUAGES;
                                InterfaceC21222a interfaceC21222a2 = this.f48754b;
                                if (menu != enumC13977m2) {
                                    if (menu == EnumC13977m.SUBTITLES) {
                                        Object obj3 = null;
                                        MediaPlayerTrackInfo mediaPlayerTrackInfo = null;
                                        switch (iIntValue) {
                                            case R.id.player_subtitles_action_off /* 2131364038 */:
                                                if (fullScreenVideoViewModel2.getSelectedSubtitleTrack() != null) {
                                                    C19446l.m25806c(null);
                                                }
                                                break;
                                            case R.id.player_subtitles_action_on /* 2131364039 */:
                                                if (fullScreenVideoViewModel2.getSelectedSubtitleTrack() == null) {
                                                    List<MediaPlayerTrackInfo> subtitleTracks = fullScreenVideoViewModel2.getSubtitleTracks();
                                                    C19446l.m25806c(subtitleTracks != null ? (MediaPlayerTrackInfo) C10083v.m14448d0(subtitleTracks) : null);
                                                }
                                                break;
                                            case R.id.player_subtitles_menu_language /* 2131364040 */:
                                                fullScreenVideoViewModel2.setBottomSheetMenuId(iIntValue);
                                                break;
                                            case R.id.player_subtitles_menu_main /* 2131364041 */:
                                            default:
                                                interfaceC21222a2.invoke();
                                                List<MediaPlayerTrackInfo> subtitleTracks2 = fullScreenVideoViewModel2.getSubtitleTracks();
                                                if (subtitleTracks2 != null) {
                                                    for (Object obj4 : subtitleTracks2) {
                                                        if (((MediaPlayerTrackInfo) obj4).getId() == iIntValue) {
                                                            obj3 = obj4;
                                                            mediaPlayerTrackInfo = (MediaPlayerTrackInfo) obj3;
                                                        }
                                                    }
                                                    mediaPlayerTrackInfo = (MediaPlayerTrackInfo) obj3;
                                                }
                                                C19446l.m25806c(mediaPlayerTrackInfo);
                                                break;
                                            case R.id.player_subtitles_menu_style /* 2131364042 */:
                                                C3671p c3671p = C3671p.f12510a;
                                                Context context2 = this.f48755c;
                                                String string = context2.getString(R.string.android_caption_appearance_key);
                                                c3671p.getClass();
                                                Intent intent = new Intent("android.settings.CAPTIONING_SETTINGS");
                                                if (string != null) {
                                                    intent.putExtra(":settings:show_fragment_args", C22902c.m29230a(new Pair(":settings:fragment_args_key", string)));
                                                }
                                                intent.setFlags(524288);
                                                context2.startActivity(intent);
                                                Toast.makeText(context2, R.string.video_player_subtitle_style_toast, 1).show();
                                                interfaceC21222a2.invoke();
                                                break;
                                        }
                                    }
                                } else {
                                    interfaceC21222a2.invoke();
                                }
                            } else if (iIntValue == EnumC13977m.LANGUAGES.getId() || iIntValue == EnumC13977m.SUBTITLES.getId()) {
                                fullScreenVideoViewModel2.setBottomSheetMenuId(iIntValue);
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objM3855d);
                }
                InterfaceC21237p interfaceC21237p = (InterfaceC21237p) objM3855d;
                c25613qMo31819i.m31917Y(false);
                C25519E1 c25519e1 = C5068n.f17224c;
                C5559T0 c5559t0M8144b = C5550O0.m8144b(((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36364C, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, 0.0f, 8);
                float f10 = fullScreenVideoViewModel.getBottomSheetMenuId() == R.id.player_subtitles_menu_main ? C13989s.f48747b : C13989s.f48748c;
                long j10 = C7017y.f23611h;
                c25613qMo31819i.mo31810P(-761360432);
                boolean zMo31797C = c25613qMo31819i.mo31797C(fullScreenVideoViewModel);
                Object objMo31795A4 = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A4 == c26305a) {
                    objMo31795A4 = new C5810o(fullScreenVideoViewModel, 7);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A4;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(-761371101);
                boolean zMo31797C2 = c25613qMo31819i.mo31797C(fullScreenVideoViewModel);
                Object objMo31795A5 = c25613qMo31819i.mo31795A();
                if (zMo31797C2 || objMo31795A5 == c26305a) {
                    objMo31795A5 = new C0310d0(fullScreenVideoViewModel, 3, interfaceC21237p);
                    c25613qMo31819i.mo31830t(objMo31795A5);
                }
                c25613qMo31819i.m31917Y(false);
                c25613q = c25613qMo31819i;
                C15475x0.m19265a(null, c5559t0M8144b, f10, j10, 0L, 0.0f, c24154n4M30308f, interfaceC21222a2, null, (InterfaceC21233l) objMo31795A5, C1853i.m3073c(-1828797973, true, new a(fullScreenVideoViewModel), c25613qMo31819i), c25613q, 3072, C13449BR.notes);
            } else {
                c25613q = c25613qMo31819i;
                fullScreenVideoViewModel.resetFadePlayerControlsJob();
            }
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C8066I0(i10);
        }
    }
}
