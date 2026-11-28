package org.bytedeco.javacpp.tools;

import java.util.Properties;
import org.osgi.annotation.versioning.ConsumerType;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@ConsumerType
public interface BuildEnabled {
    void init(Logger logger, Properties properties, String str);
}
