package com.apple.android.music.player2;

import S.C2062f1;
import S.O0;
import S.T0;
import Sa.C2141o;
import V0.C2558y;
import Z2.I0;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.ui.modal.C4132x0;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p202ja.C5125l;
import p446w0.C6461n4;
import p446w0.N2;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: com.apple.android.music.player2.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4004v {

    /* JADX INFO: renamed from: com.apple.android.music.player2.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ FullScreenVideoViewModel f47474a;

        public a(FullScreenVideoViewModel fullScreenVideoViewModel) {
            this.f47474a = fullScreenVideoViewModel;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                C4004v.a(this.f47474a.getBottomSheetMenuId(), interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.v$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player2.VideoBottomSheetContextMenuKt$VideoBottomSheetContextMenu$dismissBottomSheet$1$1$1", f = "VideoBottomSheetContextMenu.kt", l = {79}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C6461n4 f47476b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C6461n4 c6461n4, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f47476b = c6461n4;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f47476b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f47475a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f47475a = 1;
                if (this.f47476b.c(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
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
    public static final void a(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        Object next;
        C6994q c6994q;
        S0 s0A0;
        C6994q c6994qI = interfaceC6988n.i(-1838856908);
        if ((((c6994qI.e(i10) ? 4 : 2) | i11) & 3) != 2 || !c6994qI.j()) {
            c6994qI.P(-136600857);
            Object objA = c6994qI.A();
            Object obj = objA;
            if (objA == InterfaceC6988n.a.f86081a) {
                ArrayList arrayList = new ArrayList();
                p042bi.s.E(arrayList, EnumC3996m.values());
                p042bi.s.E(arrayList, EnumC3999p.values());
                c6994qI.t(arrayList);
                obj = arrayList;
            }
            c6994qI.Y(false);
            Iterator it = ((List) obj).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((l0) next).getId() != i10);
            l0 l0Var = (l0) next;
            Integer numValueOf = l0Var != null ? Integer.valueOf(l0Var.getTitle()) : null;
            if (numValueOf != null) {
                C6994q c6994q2 = c6994qI;
                S5.b(O1.q.s(c6994qI, numValueOf.intValue()), O0.h(C2062f1.e(O0.i.a.f14365a, 1.0f), 0.0f, com.apple.android.music.ui.modal.H.f50680a, 1), ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35707j.d(c6994qI), c6994q2, 48, 0, 130040);
                c6994q = c6994q2;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new C4003u(i10, i11);
            }
        }
        c6994qI.I();
        c6994q = c6994qI;
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C4003u(i10, i11);
        }
    }

    public static final void b(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(99832776);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            c6994qI.P(-761543887);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                Method enclosingMethod = b.class.getEnclosingMethod();
                objA = enclosingMethod != null ? enclosingMethod.getName() : null;
                c6994qI.t(objA);
            }
            final String str = (String) objA;
            c6994qI.Y(false);
            androidx.lifecycle.g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            final FullScreenVideoViewModel fullScreenVideoViewModel = (FullScreenVideoViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(FullScreenVideoViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            final Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            C6461n4 c6461n4F = N2.f(false, c6994qI, 0, 3);
            if (fullScreenVideoViewModel.getShowBottomSheet()) {
                fullScreenVideoViewModel.cancelFadePlayerControlsJob();
                Object objA2 = c6994qI.A();
                if (objA2 == c0912a) {
                    p506z0.S s10 = p506z0.V.f85954a;
                    objA2 = I.B0.f(c6994qI.p(), c6994qI);
                }
                Nj.G g10 = (Nj.G) objA2;
                c6994qI.P(-761518114);
                Object objA3 = c6994qI.A();
                if (objA3 == c0912a) {
                    objA3 = new androidx.navigation.fragment.f(g10, c6461n4F, fullScreenVideoViewModel, 1);
                    c6994qI.t(objA3);
                }
                final p308oi.a aVar = (p308oi.a) objA3;
                Object objD = J3.C.d(-761502606, c6994qI, false);
                if (objD == c0912a) {
                    objD = new p308oi.p(str, aVar, context) { // from class: com.apple.android.music.player2.t

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ p308oi.a f47467b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ Context f47468c;

                        {
                            this.f47467b = aVar;
                            this.f47468c = context;
                        }

                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            l0 menu = (l0) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            kotlin.jvm.internal.l.g(menu, "menu");
                            EnumC3996m enumC3996m = EnumC3996m.OVERFLOW;
                            FullScreenVideoViewModel fullScreenVideoViewModel2 = this.f47466a;
                            if (menu != enumC3996m) {
                                EnumC3996m enumC3996m2 = EnumC3996m.LANGUAGES;
                                p308oi.a aVar2 = this.f47467b;
                                if (menu != enumC3996m2) {
                                    if (menu == EnumC3996m.SUBTITLES) {
                                        Object obj3 = null;
                                        MediaPlayerTrackInfo mediaPlayerTrackInfo = null;
                                        switch (iIntValue) {
                                            case R.id.player_subtitles_action_off /* 2131364038 */:
                                                if (fullScreenVideoViewModel2.getSelectedSubtitleTrack() != null) {
                                                    C5125l.c(null);
                                                }
                                                break;
                                            case R.id.player_subtitles_action_on /* 2131364039 */:
                                                if (fullScreenVideoViewModel2.getSelectedSubtitleTrack() == null) {
                                                    List<MediaPlayerTrackInfo> subtitleTracks = fullScreenVideoViewModel2.getSubtitleTracks();
                                                    C5125l.c(subtitleTracks != null ? (MediaPlayerTrackInfo) p042bi.v.d0(subtitleTracks) : null);
                                                }
                                                break;
                                            case R.id.player_subtitles_menu_language /* 2131364040 */:
                                                fullScreenVideoViewModel2.setBottomSheetMenuId(iIntValue);
                                                break;
                                            case R.id.player_subtitles_menu_main /* 2131364041 */:
                                            default:
                                                aVar2.invoke();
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
                                                C5125l.c(mediaPlayerTrackInfo);
                                                break;
                                            case R.id.player_subtitles_menu_style /* 2131364042 */:
                                                M9.p pVar = M9.p.f12358a;
                                                Context context2 = this.f47468c;
                                                String string = context2.getString(R.string.android_caption_appearance_key);
                                                pVar.getClass();
                                                Intent intent = new Intent("android.settings.CAPTIONING_SETTINGS");
                                                if (string != null) {
                                                    intent.putExtra(":settings:show_fragment_args", p352r2.c.a(new Pair(":settings:fragment_args_key", string)));
                                                }
                                                intent.setFlags(524288);
                                                context2.startActivity(intent);
                                                Toast.makeText(context2, R.string.video_player_subtitle_style_toast, 1).show();
                                                aVar2.invoke();
                                                break;
                                        }
                                    }
                                } else {
                                    aVar2.invoke();
                                }
                            } else if (iIntValue == EnumC3996m.LANGUAGES.getId() || iIntValue == EnumC3996m.SUBTITLES.getId()) {
                                fullScreenVideoViewModel2.setBottomSheetMenuId(iIntValue);
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objD);
                }
                p308oi.p pVar = (p308oi.p) objD;
                c6994qI.Y(false);
                E1 e10 = Rb.n.f17008c;
                T0 t0B = O0.b(((p036bc.l) c6994qI.y(e10)).f35817b, ((p036bc.l) c6994qI.y(e10)).f35811C, ((p036bc.l) c6994qI.y(e10)).f35817b, 0.0f, 8);
                float f10 = fullScreenVideoViewModel.getBottomSheetMenuId() == R.id.player_subtitles_menu_main ? C4001s.f47460b : C4001s.f47461c;
                long j10 = C2558y.f23310h;
                c6994qI.P(-761360432);
                boolean zC = c6994qI.C(fullScreenVideoViewModel);
                Object objA4 = c6994qI.A();
                if (zC || objA4 == c0912a) {
                    objA4 = new C2141o(fullScreenVideoViewModel, 7);
                    c6994qI.t(objA4);
                }
                p308oi.a aVar2 = (p308oi.a) objA4;
                c6994qI.Y(false);
                c6994qI.P(-761371101);
                boolean zC2 = c6994qI.C(fullScreenVideoViewModel);
                Object objA5 = c6994qI.A();
                if (zC2 || objA5 == c0912a) {
                    objA5 = new Ba.d0(fullScreenVideoViewModel, 3, pVar);
                    c6994qI.t(objA5);
                }
                c6994qI.Y(false);
                c6994q = c6994qI;
                C4132x0.a(null, t0B, f10, j10, 0L, 0.0f, c6461n4F, aVar2, null, (p308oi.l) objA5, H0.i.c(-1828797973, true, new a(fullScreenVideoViewModel), c6994qI), c6994q, 3072, BR.notes);
            } else {
                c6994q = c6994qI;
                fullScreenVideoViewModel.resetFadePlayerControlsJob();
            }
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new I0(i10);
        }
    }
}
