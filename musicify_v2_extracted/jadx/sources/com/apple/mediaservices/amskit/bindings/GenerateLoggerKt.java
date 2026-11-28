package com.apple.mediaservices.amskit.bindings;

import A.b;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p042bi.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"generateLogger", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GenerateLoggerKt {
    public static final void generateLogger(CollectInfoMaps collectInfoMaps) {
        l.g(collectInfoMaps, "<this>");
        collectInfoMaps.Info("AMSCore::Log::Categories::All").skip();
        collectInfoMaps.Info("AMSCore::Log::Level").enumerate().annotations("@Cast(\"AMSCore::Log::Level\")").pointerTypes("byte");
        collectInfoMaps.Info("AMSCore::Log::Logger").pointerTypes("AMSCoreLogger");
        Iterator it = o.t("observe", "verbose", "debug", "info", "warn", "error", "fatal").iterator();
        while (it.hasNext()) {
            collectInfoMaps.Info(b.e("AMSCore::Log::Logger::", (String) it.next())).skip();
        }
    }
}
