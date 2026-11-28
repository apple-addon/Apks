package com.apple.android.music.collection.mediaapi.viewmodel;

import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.MediatorLiveData;
import bi.C10083v;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class UtilsKt {
    /* JADX INFO: renamed from: a */
    public static final String m15592a(MediaEntity entity) {
        C19981l.m26525g(entity, "entity");
        if (entity.getPersistentId() != null) {
            return null;
        }
        String universalCloudLibraryId = entity.getUniversalCloudLibraryId();
        return (universalCloudLibraryId == null && (universalCloudLibraryId = entity.getCloudId()) == null) ? entity.getId() : universalCloudLibraryId;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m15593b(String str) {
        return (str == null || C1708A.m2860Q(str) || !Uri.parse(str).getPathSegments().contains("personal-mix")) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m15594c(String str) {
        return (str == null || C1708A.m2860Q(str) || !Uri.parse(str).getPathSegments().contains("personal-station")) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public static final String m15595d(String str, String str2) {
        if (str2 != null && str2.length() != 0) {
            return str2;
        }
        if (str != null && !C1708A.m2860Q(str)) {
            Uri uri = Uri.parse(str);
            List<String> pathSegments = uri.getPathSegments();
            C19981l.m26524f(pathSegments, "getPathSegments(...)");
            str2 = (String) C10083v.m14456l0(pathSegments);
            C19981l.m26522d(str2);
            if (!TextUtils.isDigitsOnly(str2) && C1708A.m2849F(str2, "id", false)) {
                str2 = C1708A.m2876g0(str2, "id");
            }
            if (!C1708A.m2860Q(str2) && !TextUtils.isDigitsOnly(str2)) {
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                if (queryParameterNames.contains("id")) {
                    return uri.getQueryParameter("id");
                }
                if (queryParameterNames.contains("ids")) {
                    return uri.getQueryParameter("ids");
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: e */
    public static final MediatorLiveData m15596e(AbstractC9138H a10, AbstractC9138H b10) {
        C19981l.m26525g(a10, "a");
        C19981l.m26525g(b10, "b");
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        final C19964F c19964f = new C19964F();
        final C19964F c19964f2 = new C19964F();
        mediatorLiveData.addSource(a10, new UtilsKt$sam$androidx_lifecycle_Observer$0(new InterfaceC21233l() { // from class: com.apple.android.music.collection.mediaapi.viewmodel.A
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                c19964f.f64587a = obj;
                C19964F c19964f3 = c19964f2;
                MediatorLiveData mediatorLiveData2 = mediatorLiveData;
                T t9 = c19964f3.f64587a;
                if (obj != 0 && t9 != 0) {
                    mediatorLiveData2.setValue(new Pair(obj, t9));
                }
                return Unit.f64582a;
            }
        }));
        mediatorLiveData.addSource(b10, new UtilsKt$sam$androidx_lifecycle_Observer$0(new C11066B(c19964f2, c19964f, mediatorLiveData, 0)));
        return mediatorLiveData;
    }
}
