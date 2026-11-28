package org.bytedeco.javacpp;

import com.apple.android.music.model.notifications.InappNotificationsDB;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.tools.Logger;
import p000A.C0001b;
import p195J3.C2446B;
import p195J3.C2495e;
import p195J3.C2533x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ClassProperties extends HashMap<String, List<String>> {
    private static final Logger logger = Logger.create(ClassProperties.class);
    String[] defaultNames;
    List<Class> effectiveClasses;
    List<Class> inheritedClasses;
    boolean loaded;
    String pathSeparator;
    String platform;
    String platformExtension;
    String platformRoot;

    public ClassProperties() {
        this.defaultNames = new String[0];
        this.inheritedClasses = null;
        this.effectiveClasses = null;
        this.loaded = false;
    }

    public void addAll(String str, String... strArr) {
        if (strArr != null) {
            addAll(str, Arrays.asList(strArr));
        }
    }

    public List<String> get(String str) {
        List<String> list = (List) super.get((Object) str);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        put(str, arrayList);
        return arrayList;
    }

    public List<Class> getEffectiveClasses() {
        return this.effectiveClasses;
    }

    public List<Class> getInheritedClasses() {
        return this.inheritedClasses;
    }

    public String getProperty(String str) {
        return getProperty(str, null);
    }

    public boolean isLoaded() {
        return this.loaded;
    }

    /* JADX WARN: Code duplicated, block: B:149:0x02d0 A[PHI: r4 r5 r6 r7 r8 r9 r10 r11 r12 r13 r14 r15 r31 r32 r33 r34 r35 r36 r37 r38 r39
      0x02d0: PHI (r4v10 java.lang.String[]) = 
      (r4v5 java.lang.String[])
      (r4v7 java.lang.String[])
      (r4v5 java.lang.String[])
      (r4v5 java.lang.String[])
      (r4v5 java.lang.String[])
     binds: [B:148:0x02ce, B:214:0x03c3, B:128:0x028d, B:124:0x0282, B:120:0x0278] A[DONT_GENERATE, DONT_INLINE]
      0x02d0: PHI (r5v10 java.lang.String[]) = 
      (r5v5 java.lang.String[])
      (r5v7 java.lang.String[])
      (r5v5 java.lang.String[])
      (r5v5 java.lang.String[])
      (r5v5 java.lang.String[])
     binds: [B:148:0x02ce, B:214:0x03c3, B:128:0x028d, B:124:0x0282, B:120:0x0278] A[DONT_GENERATE, DONT_INLINE]
      0x02d0: PHI (r6v11 java.lang.String[]) = 
      (r6v7 java.lang.String[])
      (r6v8 java.lang.String[])
      (r6v7 java.lang.String[])
      (r6v7 java.lang.String[])
      (r6v7 java.lang.String[])
     binds: [B:148:0x02ce, B:214:0x03c3, B:128:0x028d, B:124:0x0282, B:120:0x0278] A[DONT_GENERATE, DONT_INLINE]
      0x02d0: PHI (r7v10 java.lang.String[]) = 
      (r7v6 java.lang.String[])
      (r7v7 java.lang.String[])
      (r7v6 java.lang.String[])
      (r7v6 java.lang.String[])
      (r7v6 java.lang.String[])
     binds: [B:148:0x02ce, B:214:0x03c3, B:128:0x028d, B:124:0x0282, B:120:0x0278] A[DONT_GENERATE, DONT_INLINE]
      0x02d0: PHI (r8v7 java.lang.String[]) = 
      (r8v3 java.lang.String[])
      (r8v4 java.lang.String[])
      (r8v3 java.lang.String[])
      (r8v3 java.lang.String[])
      (r8v3 java.lang.String[])
     binds: [B:148:0x02ce, B:214:0x03c3, B:128:0x028d, B:124:0x0282, B:120:0x0278] A[DONT_GENERATE, DONT_INLINE]
      0x02d0: PHI (r9v6 java.lang.String[]) = 
      (r9v2 java.lang.String[])
      (r9v3 java.lang.String[])
      (r9v2 java.lang.String[])
      (r9v2 java.lang.String[])
      (r9v2 java.lang.String[])
     binds: [B:148:0x02ce, B:214:0x03c3, B:128:0x028d, B:124:0x0282, B:120:0x0278] A[DONT_GENERATE, DONT_INLINE]
      0x02d0: PHI (r10v6 java.lang.String[]) = 
      (r10v2 java.lang.String[])
      (r10v3 java.lang.String[])
      (r10v2 java.lang.String[])
      (r10v2 java.lang.String[])
      (r10v2 java.lang.String[])
     binds: [B:148:0x02ce, B:214:0x03c3, B:128:0x028d, B:124:0x0282, B:120:0x0278] A[DONT_GENERATE, DONT_INLINE]
      0x02d0: PHI (r11v6 java.lang.String[]) = 
      (r11v2 java.lang.String[])
      (r11v3 java.lang.String[])
      (r11v2 java.lang.String[])
      (r11v2 java.lang.String[])
      (r11v2 java.lang.String[])
     binds: [B:148:0x02ce, B:214:0x03c3, B:128:0x028d, B:124:0x0282, B:120:0x0278] A[DONT_GENERATE, DONT_INLINE]
      0x02d0: PHI (r12v6 java.lang.String[]) = 
      (r12v2 java.lang.String[])
      (r12v3 java.lang.String[])
      (r12v2 java.lang.String[])
      (r12v2 java.lang.String[])
      (r12v2 java.lang.String[])
     binds: [B:148:0x02ce, B:214:0x03c3, B:128:0x028d, B:124:0x0282, B:120:0x0278] A[DONT_GENERATE, DONT_INLINE]
      0x02d0: PHI (r13v15 java.lang.String[]) = 
      (r13v2 java.lang.String[])
      (r13v12 java.lang.String[])
      (r13v2 java.lang.String[])
      (r13v2 java.lang.String[])
      (r13v2 java.lang.String[])
     binds: [B:148:0x02ce, B:214:0x03c3, B:128:0x028d, B:124:0x0282, B:120:0x0278] A[DONT_GENERATE, DONT_INLINE]
      0x02d0: PHI (r14v14 java.lang.String[]) = 
      (r14v2 java.lang.String[])
      (r14v11 java.lang.String[])
      (r14v2 java.lang.String[])
      (r14v2 java.lang.String[])
      (r14v2 java.lang.String[])
     binds: [B:148:0x02ce, B:214:0x03c3, B:128:0x028d, B:124:0x0282, B:120:0x0278] A[DONT_GENERATE, DONT_INLINE]
      0x02d0: PHI (r15v13 java.lang.String[]) = 
      (r15v2 java.lang.String[])
      (r15v10 java.lang.String[])
      (r15v2 java.lang.String[])
      (r15v2 java.lang.String[])
      (r15v2 java.lang.String[])
     binds: [B:148:0x02ce, B:214:0x03c3, B:128:0x028d, B:124:0x0282, B:120:0x0278] A[DONT_GENERATE, DONT_INLINE]
      0x02d0: PHI (r31v5 java.lang.String[]) = 
      (r31v1 java.lang.String[])
      (r31v2 java.lang.String[])
      (r31v1 java.lang.String[])
      (r31v1 java.lang.String[])
      (r31v1 java.lang.String[])
     binds: [B:148:0x02ce, B:214:0x03c3, B:128:0x028d, B:124:0x0282, B:120:0x0278] A[DONT_GENERATE, DONT_INLINE]
      0x02d0: PHI (r32v5 java.lang.String[]) = 
      (r32v1 java.lang.String[])
      (r32v2 java.lang.String[])
      (r32v1 java.lang.String[])
      (r32v1 java.lang.String[])
      (r32v1 java.lang.String[])
     binds: [B:148:0x02ce, B:214:0x03c3, B:128:0x028d, B:124:0x0282, B:120:0x0278] A[DONT_GENERATE, DONT_INLINE]
      0x02d0: PHI (r33v5 java.lang.String[]) = 
      (r33v1 java.lang.String[])
      (r33v2 java.lang.String[])
      (r33v1 java.lang.String[])
      (r33v1 java.lang.String[])
      (r33v1 java.lang.String[])
     binds: [B:148:0x02ce, B:214:0x03c3, B:128:0x028d, B:124:0x0282, B:120:0x0278] A[DONT_GENERATE, DONT_INLINE]
      0x02d0: PHI (r34v5 java.lang.String[]) = 
      (r34v1 java.lang.String[])
      (r34v2 java.lang.String[])
      (r34v1 java.lang.String[])
      (r34v1 java.lang.String[])
      (r34v1 java.lang.String[])
     binds: [B:148:0x02ce, B:214:0x03c3, B:128:0x028d, B:124:0x0282, B:120:0x0278] A[DONT_GENERATE, DONT_INLINE]
      0x02d0: PHI (r35v5 java.lang.String[]) = 
      (r35v1 java.lang.String[])
      (r35v2 java.lang.String[])
      (r35v1 java.lang.String[])
      (r35v1 java.lang.String[])
      (r35v1 java.lang.String[])
     binds: [B:148:0x02ce, B:214:0x03c3, B:128:0x028d, B:124:0x0282, B:120:0x0278] A[DONT_GENERATE, DONT_INLINE]
      0x02d0: PHI (r36v5 java.lang.String[]) = 
      (r36v1 java.lang.String[])
      (r36v2 java.lang.String[])
      (r36v1 java.lang.String[])
      (r36v1 java.lang.String[])
      (r36v1 java.lang.String[])
     binds: [B:148:0x02ce, B:214:0x03c3, B:128:0x028d, B:124:0x0282, B:120:0x0278] A[DONT_GENERATE, DONT_INLINE]
      0x02d0: PHI (r37v5 java.lang.String[]) = 
      (r37v1 java.lang.String[])
      (r37v2 java.lang.String[])
      (r37v1 java.lang.String[])
      (r37v1 java.lang.String[])
      (r37v1 java.lang.String[])
     binds: [B:148:0x02ce, B:214:0x03c3, B:128:0x028d, B:124:0x0282, B:120:0x0278] A[DONT_GENERATE, DONT_INLINE]
      0x02d0: PHI (r38v5 java.lang.String[]) = 
      (r38v1 java.lang.String[])
      (r38v2 java.lang.String[])
      (r38v1 java.lang.String[])
      (r38v1 java.lang.String[])
      (r38v1 java.lang.String[])
     binds: [B:148:0x02ce, B:214:0x03c3, B:128:0x028d, B:124:0x0282, B:120:0x0278] A[DONT_GENERATE, DONT_INLINE]
      0x02d0: PHI (r39v5 java.lang.String[]) = 
      (r39v1 java.lang.String[])
      (r39v2 java.lang.String[])
      (r39v1 java.lang.String[])
      (r39v1 java.lang.String[])
      (r39v1 java.lang.String[])
     binds: [B:148:0x02ce, B:214:0x03c3, B:128:0x028d, B:124:0x0282, B:120:0x0278] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x0123  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c4  */
    public void load(Class cls, boolean z10) {
        String strTarget;
        Platform[] platformArrValue;
        boolean z11;
        String strLibrary;
        int i10;
        Class enclosingClass = Loader.getEnclosingClass(cls);
        ArrayList arrayList = new ArrayList();
        arrayList.add(0, enclosingClass);
        while (!enclosingClass.isAnnotationPresent(Properties.class) && !enclosingClass.isAnnotationPresent(Platform.class) && enclosingClass.getSuperclass() != null && enclosingClass.getSuperclass() != Object.class && enclosingClass.getSuperclass() != Pointer.class) {
            enclosingClass = enclosingClass.getSuperclass();
            arrayList.add(0, enclosingClass);
        }
        if (this.effectiveClasses == null) {
            this.effectiveClasses = arrayList;
        }
        Properties properties = (Properties) enclosingClass.getAnnotation(Properties.class);
        Platform platform = (Platform) enclosingClass.getAnnotation(Platform.class);
        if (properties != null) {
            Class[] clsArrInherit = properties.inherit();
            if (z10 && clsArrInherit != null) {
                if (this.inheritedClasses == null) {
                    this.inheritedClasses = new ArrayList();
                }
                for (Class cls2 : clsArrInherit) {
                    load(cls2, z10);
                    if (!this.inheritedClasses.contains(cls2)) {
                        this.inheritedClasses.add(cls2);
                    }
                }
            }
            strTarget = properties.target();
            String strGlobal = properties.global();
            if (strGlobal.length() == 0) {
                strGlobal = strTarget;
            } else if (strTarget.length() == 0) {
                strTarget = strGlobal;
            } else {
                if (strTarget.length() > 0 && !strGlobal.contains(".")) {
                    strGlobal = C2495e.m3980a(strTarget, ".", strGlobal);
                }
                String str = strGlobal;
                strGlobal = strTarget;
                strTarget = str;
            }
            if (strGlobal.length() > 0) {
                addAll(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TARGET, strGlobal);
            }
            if (strTarget.length() > 0) {
                addAll("global", strTarget);
            }
            String strHelper = properties.helper();
            if (strHelper.length() > 0 && !strHelper.contains(".")) {
                strHelper = C2495e.m3980a(strGlobal, ".", strHelper);
            }
            if (strHelper.length() > 0) {
                addAll("helper", strHelper);
            }
            String[] strArrNames = properties.names();
            if (strArrNames.length > 0) {
                this.defaultNames = strArrNames;
            }
            platformArrValue = properties.value();
        } else {
            strTarget = null;
            platformArrValue = null;
        }
        if (platform != null) {
            if (platformArrValue == null) {
                platformArrValue = new Platform[]{platform};
            } else {
                platformArrValue = (Platform[]) Arrays.copyOf(platformArrValue, platformArrValue.length + 1);
                platformArrValue[platformArrValue.length - 1] = platform;
            }
        }
        if (platformArrValue == null) {
            z11 = false;
        } else if (platformArrValue.length > ((properties == null || platform == null) ? 0 : 1)) {
            z11 = true;
        } else {
            z11 = false;
        }
        String[] strArr = new String[0];
        String[] strArr2 = new String[0];
        String[] strArr3 = new String[0];
        String[] strArr4 = new String[0];
        String[] strArr5 = new String[0];
        String[] strArr6 = new String[0];
        String[] strArr7 = new String[0];
        String[] strArr8 = new String[0];
        String[] strArr9 = new String[0];
        boolean z12 = z11;
        String[] strArr10 = new String[0];
        String[] strArr11 = new String[0];
        String[] strArr12 = new String[0];
        String[] strArr13 = new String[0];
        String[] strArr14 = new String[0];
        String[] strArr15 = new String[0];
        String[] strArr16 = new String[0];
        String[] strArr17 = new String[0];
        String[] strArr18 = new String[0];
        String[] strArr19 = new String[0];
        String[] strArr20 = new String[0];
        String[] strArr21 = new String[0];
        String strConcat = "jni".concat(enclosingClass.getSimpleName());
        if (!z12) {
            List<String> list = get("global");
            if (list == null || list.size() <= 0) {
                strLibrary = strConcat;
            } else {
                String str2 = (String) C2533x.m4042b(1, list);
                strLibrary = "jni" + str2.substring(str2.lastIndexOf(46) + 1);
            }
        } else if (strTarget == null || strTarget.length() <= 0) {
            strLibrary = strConcat;
        } else {
            strLibrary = "jni" + strTarget.substring(strTarget.lastIndexOf(46) + 1);
        }
        if (platformArrValue == null) {
            platformArrValue = new Platform[0];
        }
        int length = platformArrValue.length;
        String[] strArrPragma = strArr;
        String[] strArrLinkpath = strArr9;
        String[] strArrDefine = strArr2;
        String[] strArrExclude = strArr3;
        String[] strArrInclude = strArr4;
        String[] strArrCinclude = strArr5;
        String[] strArrIncludepath = strArr6;
        String[] strArrIncluderesource = strArr7;
        String[] strArrLinkresource = strArr10;
        String[] strArrLink = strArr11;
        String[] strArrFrameworkpath = strArr12;
        String[] strArrFramework = strArr13;
        String[] strArrPreloadpath = strArr14;
        String[] strArrPreloadresource = strArr15;
        String[] strArrPreload = strArr16;
        String[] strArrResourcepath = strArr17;
        String[] strArrResource = strArr18;
        String[] strArrExtension = strArr19;
        String[] strArrExecutable = strArr21;
        Class cls3 = enclosingClass;
        Platform[] platformArr = platformArrValue;
        String[] strArrCompiler = strArr8;
        String[] strArrExecutablepath = strArr20;
        int i11 = 0;
        while (i11 < length) {
            Platform platform2 = platformArr[i11];
            int i12 = i11;
            int i13 = length;
            String str3 = strLibrary;
            String[][] strArr22 = {platform2.value().length > 0 ? platform2.value() : this.defaultNames, platform2.not(), platform2.pattern()};
            boolean[] zArr = {false, false, false};
            int i14 = 0;
            while (i14 < 3) {
                String[] strArr23 = strArr22[i14];
                boolean[] zArr2 = zArr;
                int length2 = strArr23.length;
                int i15 = 0;
                while (true) {
                    if (i15 < length2) {
                        int i16 = i15;
                        String str4 = strArr23[i16];
                        int i17 = length2;
                        if ((i14 >= 2 || !this.platform.startsWith(str4)) && (str4.length() <= 0 || !this.platform.matches(str4))) {
                            i15 = i16 + 1;
                            length2 = i17;
                        } else {
                            zArr2[i14] = true;
                        }
                    }
                    i14++;
                    zArr = zArr2;
                }
            }
            boolean[] zArr3 = zArr;
            if ((strArr22[0].length == 0 || zArr3[0]) && ((strArr22[1].length == 0 || !zArr3[1]) && (strArr22[2].length == 0 || zArr3[2]))) {
                boolean z13 = platform2.extension().length == 0 || (Loader.isLoadLibraries() && this.platformExtension == null);
                String[] strArrExtension2 = platform2.extension();
                int length3 = strArrExtension2.length;
                boolean z14 = z13;
                int i18 = 0;
                while (i18 < length3) {
                    int i19 = length3;
                    String str5 = strArrExtension2[i18];
                    int i20 = i18;
                    String str6 = this.platformExtension;
                    if (str6 != null && str6.length() > 0 && this.platformExtension.endsWith(str5)) {
                        z14 = true;
                        break;
                    } else {
                        i18 = i20 + 1;
                        length3 = i19;
                    }
                }
                if (z14) {
                    if (platform2.pragma().length > 0) {
                        strArrPragma = platform2.pragma();
                    }
                    if (platform2.define().length > 0) {
                        strArrDefine = platform2.define();
                    }
                    if (platform2.exclude().length > 0) {
                        strArrExclude = platform2.exclude();
                    }
                    if (platform2.include().length > 0) {
                        strArrInclude = platform2.include();
                    }
                    if (platform2.cinclude().length > 0) {
                        strArrCinclude = platform2.cinclude();
                    }
                    if (platform2.includepath().length > 0) {
                        strArrIncludepath = platform2.includepath();
                    }
                    if (platform2.includeresource().length > 0) {
                        strArrIncluderesource = platform2.includeresource();
                    }
                    if (platform2.compiler().length > 0) {
                        strArrCompiler = platform2.compiler();
                    }
                    if (platform2.linkpath().length > 0) {
                        strArrLinkpath = platform2.linkpath();
                    }
                    if (platform2.linkresource().length > 0) {
                        strArrLinkresource = platform2.linkresource();
                    }
                    if (platform2.link().length > 0) {
                        strArrLink = platform2.link();
                    }
                    if (platform2.frameworkpath().length > 0) {
                        strArrFrameworkpath = platform2.frameworkpath();
                    }
                    if (platform2.framework().length > 0) {
                        strArrFramework = platform2.framework();
                    }
                    if (platform2.preloadresource().length > 0) {
                        strArrPreloadresource = platform2.preloadresource();
                    }
                    if (platform2.preloadpath().length > 0) {
                        strArrPreloadpath = platform2.preloadpath();
                    }
                    if (platform2.preload().length > 0) {
                        strArrPreload = platform2.preload();
                    }
                    if (platform2.resourcepath().length > 0) {
                        strArrResourcepath = platform2.resourcepath();
                    }
                    if (platform2.resource().length > 0) {
                        strArrResource = platform2.resource();
                    }
                    if (platform2.extension().length > 0) {
                        strArrExtension = platform2.extension();
                    }
                    if (platform2.executablepath().length > 0) {
                        strArrExecutablepath = platform2.executablepath();
                    }
                    if (platform2.executable().length > 0) {
                        strArrExecutable = platform2.executable();
                    }
                    if (platform2.library().length() > 0) {
                        strLibrary = platform2.library();
                    } else {
                        strLibrary = str3;
                    }
                } else {
                    strLibrary = str3;
                }
            } else {
                strLibrary = str3;
            }
            i11 = i12 + 1;
            length = i13;
        }
        String str7 = strLibrary;
        int i21 = 0;
        while (i21 < strArrIncluderesource.length) {
            String str8 = strArrIncluderesource[i21];
            if (str8.startsWith("/")) {
                i10 = i21;
                strArrResourcepath = strArrResourcepath;
            } else {
                i10 = i21;
                String strReplace = cls.getName().replace('.', '/');
                int iLastIndexOf = strReplace.lastIndexOf(47);
                if (iLastIndexOf >= 0) {
                    str8 = strReplace.substring(0, iLastIndexOf + 1) + str8;
                }
                strArrIncluderesource[i10] = C0001b.m5e("/", str8);
            }
            i21 = i10 + 1;
            strArrExecutablepath = strArrExecutablepath;
            strArrResource = strArrResource;
            strArrResourcepath = strArrResourcepath;
        }
        String[] strArr24 = strArrResourcepath;
        String[] strArr25 = strArrResource;
        String[] strArr26 = strArrExecutablepath;
        int i22 = 0;
        while (i22 < strArrLinkresource.length) {
            String str9 = strArrLinkresource[i22];
            if (str9.startsWith("/")) {
                i22 = i22;
            } else {
                String strReplace2 = cls.getName().replace('.', '/');
                int iLastIndexOf2 = strReplace2.lastIndexOf(47);
                if (iLastIndexOf2 >= 0) {
                    str9 = strReplace2.substring(0, iLastIndexOf2 + 1) + str9;
                }
                strArrLinkresource[i22] = C0001b.m5e("/", str9);
            }
            i22++;
        }
        addAll("platform.pragma", strArrPragma);
        addAll("platform.define", strArrDefine);
        addAll("platform.exclude", strArrExclude);
        addAll("platform.include", strArrInclude);
        addAll("platform.cinclude", strArrCinclude);
        addAll("platform.includepath", strArrIncludepath);
        addAll("platform.includeresource", strArrIncluderesource);
        addAll("platform.compiler.*", strArrCompiler);
        addAll("platform.linkpath", strArrLinkpath);
        addAll("platform.linkresource", strArrLinkresource);
        addAll("platform.link", strArrLink);
        addAll("platform.frameworkpath", strArrFrameworkpath);
        addAll("platform.framework", strArrFramework);
        addAll("platform.preloadresource", strArrPreloadresource);
        addAll("platform.preloadpath", strArrPreloadpath);
        addAll("platform.preload", strArrPreload);
        addAll("platform.resourcepath", strArr24);
        addAll("platform.resource", strArr25);
        String str10 = this.platformExtension;
        if (str10 == null || str10.length() == 0) {
            addAll("platform.extension", strArrExtension);
        }
        addAll("platform.executablepath", strArr26);
        addAll("platform.executable", strArrExecutable);
        if (z12 || getProperty("platform.library", "").length() == 0) {
            setProperty("platform.library", str7);
        }
        if (LoadEnabled.class.isAssignableFrom(cls3)) {
            try {
                ((LoadEnabled) cls3.newInstance()).init(this);
            } catch (ClassCastException | IllegalAccessException | InstantiationException e10) {
                logger.warn("Could not create an instance of " + cls3 + ": " + e10);
            }
        }
        this.loaded |= z12;
    }

    public String setProperty(String str, String str2) {
        List<String> list = get(str);
        String str3 = list.isEmpty() ? null : list.get(0);
        list.clear();
        addAll(str, str2);
        return str3;
    }

    public void addAll(String str, Collection<String> collection) {
        if (collection != null) {
            String str2 = (str.equals("platform.compiler") || str.equals("platform.sysroot") || str.equals("platform.toolchain") || str.equals("platform.includepath") || str.equals("platform.linkpath")) ? this.platformRoot : null;
            List<String> list = get(str);
            Iterator<String> it = collection.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next != null) {
                    if (str2 != null && !new File(next).isAbsolute() && new File(str2.concat(next)).exists()) {
                        next = str2.concat(next);
                    }
                    if (!list.contains(next)) {
                        list.add(next);
                    }
                }
            }
        }
    }

    public String getProperty(String str, String str2) {
        List<String> list = get(str);
        return list.isEmpty() ? str2 : list.get(0);
    }

    public ClassProperties(java.util.Properties properties) {
        this.defaultNames = new String[0];
        this.inheritedClasses = null;
        this.effectiveClasses = null;
        this.loaded = false;
        this.platform = properties.getProperty("platform");
        this.platformExtension = properties.getProperty("platform.extension");
        this.platformRoot = properties.getProperty("platform.root");
        this.pathSeparator = properties.getProperty("platform.path.separator");
        String str = this.platformRoot;
        if (str == null || str.length() == 0) {
            this.platformRoot = ".";
        }
        String str2 = this.platformRoot;
        String str3 = File.separator;
        if (!str2.endsWith(str3)) {
            this.platformRoot = C2446B.m3847a(new StringBuilder(), this.platformRoot, str3);
        }
        for (Map.Entry entry : properties.entrySet()) {
            String str4 = (String) entry.getKey();
            String str5 = (String) entry.getValue();
            if (str5 != null && str5.length() != 0) {
                if (!str4.equals("platform.includepath") && !str4.equals("platform.includeresource") && !str4.equals("platform.include") && !str4.equals("platform.linkpath") && !str4.equals("platform.linkresource") && !str4.equals("platform.link") && !str4.equals("platform.preloadpath") && !str4.equals("platform.preloadresource") && !str4.equals("platform.preload") && !str4.equals("platform.resourcepath") && !str4.equals("platform.resource") && !str4.equals("platform.frameworkpath") && !str4.equals("platform.framework") && !str4.equals("platform.executablepath") && !str4.equals("platform.executable") && !str4.equals("platform.compiler.*") && !str4.equals("platform.library.suffix") && !str4.equals("platform.extension")) {
                    setProperty(str4, str5);
                } else {
                    addAll(str4, str5.split(this.pathSeparator));
                }
            }
        }
    }
}
