package p896ub;

import ai.C8541r;
import android.net.Uri;
import bi.C10083v;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.modelprivate.Criteria;
import com.apple.android.music.storeapi.modelprivate.FpdiConfig;
import com.apple.android.music.storeapi.modelprivate.FpdiSignParams;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.SignedAction;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import p067D1.C0767v;
import p149Gj.C1708A;
import p149Gj.C1732w;

/* JADX INFO: renamed from: ub.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23440c implements InterfaceC23443f {

    /* JADX INFO: renamed from: a */
    public final String f78262a = C23440c.class.getSimpleName();

    /* JADX INFO: renamed from: ub.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.operations.decorators.FpdiRequestDecorator", m24904f = "FpdiRequestDecorator.kt", m24905l = {138, C13449BR.hasOwnerRequestedToFollow, C13449BR.hasPrevious}, m24906m = "apply")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public Object f78263a;

        /* JADX INFO: renamed from: b */
        public Request f78264b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f78265c;

        /* JADX INFO: renamed from: e */
        public int f78267e;

        public a(AbstractC18775c abstractC18775c) {
            super(abstractC18775c);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f78265c = obj;
            this.f78267e |= Integer.MIN_VALUE;
            return C23440c.this.mo29726a(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:147:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a2 A[PHI: r16
      0x00a2: PHI (r16v3 java.lang.String) = 
      (r16v0 java.lang.String)
      (r16v0 java.lang.String)
      (r16v0 java.lang.String)
      (r16v0 java.lang.String)
      (r16v1 java.lang.String)
      (r16v0 java.lang.String)
      (r16v0 java.lang.String)
      (r16v0 java.lang.String)
      (r16v0 java.lang.String)
      (r16v2 java.lang.String)
      (r16v0 java.lang.String)
      (r16v0 java.lang.String)
      (r16v0 java.lang.String)
     binds: [B:83:0x018c, B:94:0x01c9, B:75:0x0166, B:78:0x0174, B:79:0x0176, B:62:0x013b, B:64:0x0141, B:67:0x0149, B:69:0x014f, B:71:0x0153, B:35:0x00b2, B:55:0x0125, B:30:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x0100  */
    /* JADX WARN: Code duplicated, block: B:50:0x010c  */
    /* JADX WARN: Code duplicated, block: B:52:0x010f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r18v6 java.lang.Object, still in use, count: 2, list:
          (r18v6 java.lang.Object) from 0x00fc: PHI (r18 I:??) = (r18v3 java.lang.Object), (r18v6 java.lang.Object) binds: [B:46:0x00fa, B:149:0x00fc] A[DONT_GENERATE, DONT_INLINE]
          (r18v6 java.lang.Object) from 0x00e7: CHECK_CAST (kotlin.Pair) (r18v6 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // p896ub.InterfaceC23443f
    /* JADX INFO: renamed from: a */
    public final java.lang.Object mo29726a(com.apple.android.music.storeapi.modelprivate.Request r25, kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
        /*
            Method dump skipped, instruction units count: 750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p896ub.C23440c.mo29726a(com.apple.android.music.storeapi.modelprivate.Request, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:103:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:118:0x0210 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0210 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:67:0x0129  */
    /* JADX WARN: Code duplicated, block: B:69:0x012f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:87:0x0185  */
    /* JADX WARN: Code duplicated, block: B:89:0x018b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0190  */
    /* JADX WARN: Code duplicated, block: B:92:0x0193  */
    /* JADX WARN: Code duplicated, block: B:99:0x01cd  */
    /* JADX WARN: Instruction removed from duplicated block: B:101:0x01ef, please report this as an issue */
    /* JADX INFO: renamed from: c */
    public final Object m29728c(Request request, AbstractC18775c abstractC18775c) throws Exception {
        C23441d c23441d;
        Criteria criteria;
        Criteria criteria2;
        Criteria criteria3;
        Criteria criteria4;
        Map<String, String[]> action;
        String[] strArr;
        int i10;
        String path;
        String path2;
        String urlRegex;
        String host;
        Uri uri;
        String host2;
        if (abstractC18775c instanceof C23441d) {
            c23441d = (C23441d) abstractC18775c;
            int i11 = c23441d.f78272e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c23441d.f78272e = i11 - Integer.MIN_VALUE;
            } else {
                c23441d = new C23441d(this, abstractC18775c);
            }
        } else {
            c23441d = new C23441d(this, abstractC18775c);
        }
        Object objM26789b = c23441d.f78270c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c23441d.f78272e;
        if (i12 == 0) {
            C8541r.m11034b(objM26789b);
            C20307b c20307bM1394e = C0767v.m1394e();
            c23441d.f78268a = this;
            c23441d.f78269b = request;
            c23441d.f78272e = 1;
            objM26789b = C20307b.m26789b(c20307bM1394e, null, c23441d, 3);
            if (objM26789b == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            request = c23441d.f78269b;
            this = c23441d.f78268a;
            C8541r.m11034b(objM26789b);
        }
        Map map = (Map) ((Bag) objM26789b).valueFromPath((Object) null, "fpdi-config");
        if (map != null) {
            FpdiConfig fpdiConfig = (FpdiConfig) new Gson().fromJson(new Gson().toJson(map), FpdiConfig.class);
            SignedAction[] signedActions = fpdiConfig.getSignedActions();
            if (signedActions == null || signedActions.length == 0) {
                String str = this.f78262a;
                map.toString();
                return null;
            }
            for (SignedAction signedAction : fpdiConfig.getSignedActions()) {
                String str2 = this.f78262a;
                Criteria criteria5 = signedAction.getCriteria();
                String host3 = criteria5 != null ? criteria5.getHost() : null;
                if (host3 != null && host3.length() != 0) {
                    criteria = signedAction.getCriteria();
                    if (criteria != null) {
                        criteria2 = signedAction.getCriteria();
                        if (criteria2 != null) {
                            criteria3 = signedAction.getCriteria();
                            if (criteria3 != null) {
                                criteria4 = signedAction.getCriteria();
                                if (criteria4 != null) {
                                    action = criteria4.getAction();
                                } else {
                                    action = null;
                                }
                                if (action == null) {
                                }
                                Uri uri2 = request.getUri();
                                signedAction.toString();
                                Objects.toString(uri2);
                                return new FpdiSignParams(signedAction, fpdiConfig);
                            }
                            criteria4 = signedAction.getCriteria();
                            if (criteria4 != null) {
                                action = criteria4.getAction();
                            } else {
                                action = null;
                            }
                            if (action == null) {
                            }
                            Uri uri3 = request.getUri();
                            signedAction.toString();
                            Objects.toString(uri3);
                            return new FpdiSignParams(signedAction, fpdiConfig);
                        }
                        criteria3 = signedAction.getCriteria();
                        if (criteria3 != null) {
                            criteria4 = signedAction.getCriteria();
                            if (criteria4 != null) {
                                action = criteria4.getAction();
                            } else {
                                action = null;
                            }
                            if (action == null) {
                            }
                            Uri uri4 = request.getUri();
                            signedAction.toString();
                            Objects.toString(uri4);
                            return new FpdiSignParams(signedAction, fpdiConfig);
                        }
                        criteria4 = signedAction.getCriteria();
                        if (criteria4 != null) {
                            action = criteria4.getAction();
                        } else {
                            action = null;
                        }
                        if (action == null) {
                        }
                        Uri uri5 = request.getUri();
                        signedAction.toString();
                        Objects.toString(uri5);
                        return new FpdiSignParams(signedAction, fpdiConfig);
                    }
                    criteria2 = signedAction.getCriteria();
                    if (criteria2 != null) {
                        criteria3 = signedAction.getCriteria();
                        if (criteria3 != null) {
                            criteria4 = signedAction.getCriteria();
                            if (criteria4 != null) {
                                action = criteria4.getAction();
                            } else {
                                action = null;
                            }
                            if (action == null) {
                            }
                            Uri uri6 = request.getUri();
                            signedAction.toString();
                            Objects.toString(uri6);
                            return new FpdiSignParams(signedAction, fpdiConfig);
                        }
                        criteria4 = signedAction.getCriteria();
                        if (criteria4 != null) {
                            action = criteria4.getAction();
                        } else {
                            action = null;
                        }
                        if (action == null) {
                        }
                        Uri uri7 = request.getUri();
                        signedAction.toString();
                        Objects.toString(uri7);
                        return new FpdiSignParams(signedAction, fpdiConfig);
                    }
                    criteria3 = signedAction.getCriteria();
                    if (criteria3 != null) {
                        criteria4 = signedAction.getCriteria();
                        if (criteria4 != null) {
                            action = criteria4.getAction();
                        } else {
                            action = null;
                        }
                        if (action == null) {
                        }
                        Uri uri8 = request.getUri();
                        signedAction.toString();
                        Objects.toString(uri8);
                        return new FpdiSignParams(signedAction, fpdiConfig);
                    }
                    criteria4 = signedAction.getCriteria();
                    if (criteria4 != null) {
                        action = criteria4.getAction();
                    } else {
                        action = null;
                    }
                    if (action == null) {
                    }
                    Uri uri9 = request.getUri();
                    signedAction.toString();
                    Objects.toString(uri9);
                    return new FpdiSignParams(signedAction, fpdiConfig);
                }
                Criteria criteria6 = signedAction.getCriteria();
                String urlRegex2 = criteria6 != null ? criteria6.getUrlRegex() : null;
                if ((urlRegex2 == null || urlRegex2.length() == 0) && signedAction.getActions() == null) {
                    signedAction.toString();
                } else {
                    criteria = signedAction.getCriteria();
                    if (criteria != null || (host = criteria.getHost()) == null || host.length() <= 0 || (uri = request.getUri()) == null || (host2 = uri.getHost()) == null || !C1732w.m2979x(host2, signedAction.getCriteria().getHost(), false)) {
                        criteria2 = signedAction.getCriteria();
                        if (criteria2 != null || (urlRegex = criteria2.getUrlRegex()) == null || urlRegex.length() <= 0 || request.getUri() == null) {
                            criteria3 = signedAction.getCriteria();
                            if (criteria3 != null || (path2 = criteria3.getPath()) == null || path2.length() <= 0 || request.getUri() == null) {
                                criteria4 = signedAction.getCriteria();
                                if (criteria4 != null) {
                                    action = criteria4.getAction();
                                } else {
                                    action = null;
                                }
                                if (action == null && request.getUri() != null) {
                                    Uri uri10 = request.getUri();
                                    C19981l.m26522d(uri10);
                                    String path3 = uri10.getPath();
                                    if (path3 != null) {
                                        if (C1732w.m2973E(path3, "/" + C10083v.m14447c0(signedAction.getCriteria().getAction().keySet()), false)) {
                                            strArr = signedAction.getCriteria().getAction().get(C10083v.m14447c0(signedAction.getCriteria().getAction().keySet()));
                                            if (strArr != null) {
                                                for (String str3 : strArr) {
                                                    Uri uri11 = request.getUri();
                                                    C19981l.m26522d(uri11);
                                                    path = uri11.getPath();
                                                    if (path != null || !C1708A.m2849F(path, str3, false)) {
                                                    }
                                                }
                                            }
                                        }
                                        signedAction.toString();
                                    } else {
                                        strArr = signedAction.getCriteria().getAction().get(C10083v.m14447c0(signedAction.getCriteria().getAction().keySet()));
                                        if (strArr != null) {
                                            while (i10 < r8) {
                                                Uri uri12 = request.getUri();
                                                C19981l.m26522d(uri12);
                                                path = uri12.getPath();
                                                if (path != null) {
                                                }
                                            }
                                            signedAction.toString();
                                        }
                                    }
                                }
                                Uri uri13 = request.getUri();
                                signedAction.toString();
                                Objects.toString(uri13);
                                return new FpdiSignParams(signedAction, fpdiConfig);
                            }
                            Uri uri14 = request.getUri();
                            C19981l.m26522d(uri14);
                            List<String> pathSegments = uri14.getPathSegments();
                            C19981l.m26524f(pathSegments, "getPathSegments(...)");
                            List<String> list = pathSegments;
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                Iterator<T> it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (C19981l.m26521c((String) it.next(), signedAction.getCriteria().getPath())) {
                                            criteria4 = signedAction.getCriteria();
                                            if (criteria4 != null) {
                                                action = criteria4.getAction();
                                            } else {
                                                action = null;
                                            }
                                            if (action == null) {
                                            }
                                            Uri uri15 = request.getUri();
                                            signedAction.toString();
                                            Objects.toString(uri15);
                                            return new FpdiSignParams(signedAction, fpdiConfig);
                                        }
                                    }
                                }
                            }
                            signedAction.toString();
                        } else {
                            String pattern = signedAction.getCriteria().getUrlRegex();
                            C19981l.m26525g(pattern, "pattern");
                            Pattern patternCompile = Pattern.compile(pattern);
                            C19981l.m26524f(patternCompile, "compile(...)");
                            if (patternCompile.matcher(String.valueOf(request.getUri())).matches()) {
                                criteria3 = signedAction.getCriteria();
                                if (criteria3 != null) {
                                    criteria4 = signedAction.getCriteria();
                                    if (criteria4 != null) {
                                        action = criteria4.getAction();
                                    } else {
                                        action = null;
                                    }
                                    if (action == null) {
                                    }
                                    Uri uri16 = request.getUri();
                                    signedAction.toString();
                                    Objects.toString(uri16);
                                    return new FpdiSignParams(signedAction, fpdiConfig);
                                }
                                criteria4 = signedAction.getCriteria();
                                if (criteria4 != null) {
                                    action = criteria4.getAction();
                                } else {
                                    action = null;
                                }
                                if (action == null) {
                                }
                                Uri uri17 = request.getUri();
                                signedAction.toString();
                                Objects.toString(uri17);
                                return new FpdiSignParams(signedAction, fpdiConfig);
                            }
                            signedAction.toString();
                        }
                    } else {
                        signedAction.toString();
                    }
                }
            }
        }
        return null;
    }

    @Override // p896ub.InterfaceC23443f
    /* JADX INFO: renamed from: b */
    public final void mo29727b(Request request) {
    }
}
